package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.pago.*;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.exceptions.EntidadNoEncontradaException;
import manosunidasuy.proyectoasurs3.exceptions.PagoInvalidoException;
import manosunidasuy.proyectoasurs3.filters.PagoRepositoryCustom;
import manosunidasuy.proyectoasurs3.mapper.PagoMapper;
import manosunidasuy.proyectoasurs3.model.*;
import manosunidasuy.proyectoasurs3.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PagoService {

    private final PagoRepository pagoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ActividadRepository actividadRepository;
    private final ReservaEspacioRepository reservaRepository;
    private final PagoRepositoryCustom pagoRepositoryCustom;

    @Autowired
    public PagoService(PagoRepository pagoRepository,
                       UsuarioRepository usuarioRepository,
                       ActividadRepository actividadRepository,
                       ReservaEspacioRepository reservaRepository,
                       PagoRepositoryCustom pagoRepositoryCustom) {
        this.pagoRepository = pagoRepository;
        this.usuarioRepository = usuarioRepository;
        this.actividadRepository = actividadRepository;
        this.reservaRepository = reservaRepository;
        this.pagoRepositoryCustom = pagoRepositoryCustom;
    }

    // Crear cuota
    public PagoCuotaResponseDTO crearPagoCuota(PagoCuotaRequestDTO dto) {
        validarDatosGenerales(dto.getFechaCobro(), dto.getMonto(), dto.getFormaCobro(), dto.getIdUsuario());

        Usuario usuario = obtenerUsuario(dto.getIdUsuario());

        if (usuario.getTipoUsuario() != TipoUsuario.SOCIO) {
            throw new PagoInvalidoException("Solo los usuarios con tipo SOCIO pueden realizar pagos de cuota.");
        }

        Pago pago = PagoMapper.toEntity(dto, usuario);
        pagoRepository.save(pago);
        return PagoMapper.toCuotaResponseDTO(pago);
    }

    // Crear actividad o reserva
    public PagoActividadReservaResponseDTO crearPagoActividadOReserva(PagoActividadReservaRequestDTO dto) {
        validarDatosGenerales(dto.getFechaCobro(), dto.getMonto(), dto.getFormaCobro(), dto.getIdUsuario());

        boolean tieneActividad = dto.getIdActividad() != null;
        boolean tieneReserva = dto.getIdReserva() != null;

        if (!tieneActividad && !tieneReserva) {
            throw new PagoInvalidoException("Debe asociar el pago a una actividad o a una reserva.");
        }
        if (tieneActividad && tieneReserva) {
            throw new PagoInvalidoException("El pago no puede estar asociado a actividad y reserva al mismo tiempo.");
        }

        Usuario usuario = obtenerUsuario(dto.getIdUsuario());

        Actividad actividad = tieneActividad
                ? actividadRepository.findById(dto.getIdActividad())
                .orElseThrow(() -> new EntidadNoEncontradaException("Actividad no encontrada con id: " + dto.getIdActividad()))
                : null;

        ReservaEspacio reserva = tieneReserva
                ? reservaRepository.findById(dto.getIdReserva())
                .orElseThrow(() -> new EntidadNoEncontradaException("Reserva no encontrada con id: " + dto.getIdReserva()))
                : null;

        Pago pago = PagoMapper.toEntity(dto, usuario, actividad, reserva);
        pagoRepository.save(pago);
        return PagoMapper.toActividadReservaResponseDTO(pago);
    }

    // Modificar cuota
    public PagoCuotaResponseDTO modificarPagoCuota(Long id, PagoCuotaRequestDTO dto) {
        validarDatosGenerales(dto.getFechaCobro(), dto.getMonto(), dto.getFormaCobro(), dto.getIdUsuario());

        Pago pago = obtenerPagoExistente(id);
        Usuario usuario = obtenerUsuario(dto.getIdUsuario());


        pago.setFechaCobro(dto.getFechaCobro());
        pago.setMonto(dto.getMonto());
        pago.setFormaCobro(dto.getFormaCobro());
        pago.setUsuario(usuario);
        pago.setCuota(true);
        pago.setActividad(null);
        pago.setReserva(null);

        pagoRepository.save(pago);
        return PagoMapper.toCuotaResponseDTO(pago);
    }

    // Modificar actividad o reserva
    public PagoActividadReservaResponseDTO modificarPagoActividadOReserva(Long id, PagoActividadReservaRequestDTO dto) {
        validarDatosGenerales(dto.getFechaCobro(), dto.getMonto(), dto.getFormaCobro(), dto.getIdUsuario());

        boolean tieneActividad = dto.getIdActividad() != null;
        boolean tieneReserva = dto.getIdReserva() != null;

        if (!tieneActividad && !tieneReserva) {
            throw new PagoInvalidoException("Debe asociar el pago a una actividad o una reserva.");
        }
        if (tieneActividad && tieneReserva) {
            throw new PagoInvalidoException("El pago no puede estar asociado a actividad y reserva al mismo tiempo.");
        }

        Pago pago = obtenerPagoExistente(id);
        Usuario usuario = obtenerUsuario(dto.getIdUsuario());

        Actividad actividad = tieneActividad
                ? actividadRepository.findById(dto.getIdActividad())
                .orElseThrow(() -> new EntidadNoEncontradaException("Actividad no encontrada con id: " + dto.getIdActividad()))
                : null;

        ReservaEspacio reserva = tieneReserva
                ? reservaRepository.findById(dto.getIdReserva())
                .orElseThrow(() -> new EntidadNoEncontradaException("Reserva no encontrada con id: " + dto.getIdReserva()))
                : null;

        pago.setFechaCobro(dto.getFechaCobro());
        pago.setMonto(dto.getMonto());
        pago.setFormaCobro(dto.getFormaCobro());
        pago.setUsuario(usuario);
        pago.setCuota(false);
        pago.setActividad(actividad);
        pago.setReserva(reserva);

        pagoRepository.save(pago);
        return PagoMapper.toActividadReservaResponseDTO(pago);
    }

    // Eliminar
    public void eliminarPago(Long id) {
        Pago pago = obtenerPagoExistente(id);
        pagoRepository.delete(pago);
    }

    // Buscar con filtros
    public List<?> buscarPorFiltros(Long idUsuario, LocalDate desde, LocalDate hasta,
                                                  TipoCobro formaCobro, Boolean tieneActividad,
                                                  Boolean tieneReserva, Boolean cuota, int pageNumber, int pagesize) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Optional<Usuario> user = usuarioRepository.findByCorreo(auth.getName());
        List<Pago> pagos = pagoRepositoryCustom.buscarPorFiltros(
                idUsuario, desde, hasta, formaCobro, tieneActividad, tieneReserva, cuota, pageNumber, pagesize);
        if(user.get().getTipoUsuario() == TipoUsuario.ADMIN){
            return pagos.stream()
                    .map(PagoMapper::pagoAAdminDTO)
                    .collect(Collectors.toList());
        } else {
            return pagos.stream()
                    .map(PagoMapper::toResponseDTO)
                    .collect(Collectors.toList());
        }
    }

    // Validación general
    private void validarDatosGenerales(LocalDate fechaCobro, BigDecimal monto, TipoCobro formaCobro, Long idUsuario) {
        if (fechaCobro == null) throw new PagoInvalidoException("La fecha de cobro no puede ser nula.");
        if (fechaCobro.isAfter(LocalDate.now())) throw new PagoInvalidoException("La fecha de cobro no puede ser en el futuro.");
        if (formaCobro == null) throw new PagoInvalidoException("La forma de cobro no puede ser nula.");
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) throw new PagoInvalidoException("El monto debe ser mayor a 0.");
        if (idUsuario == null) throw new PagoInvalidoException("Debe proporcionar un ID de usuario.");
    }

    private Usuario obtenerUsuario(Long idUsuario) {
        return usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new EntidadNoEncontradaException("Usuario no encontrado con id: " + idUsuario));
    }

    private Pago obtenerPagoExistente(Long id) {
        return pagoRepository.findById(id)
                .orElseThrow(() -> new EntidadNoEncontradaException("Pago no encontrado con id: " + id));
    }
}
