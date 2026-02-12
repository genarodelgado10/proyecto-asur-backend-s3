package manosunidasuy.proyectoasurs3.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEspacioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEspacioResponseDTO;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEstadoResponse;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.exceptions.EspacioNoEncontradoException;
import manosunidasuy.proyectoasurs3.exceptions.ReservaNoActivaException;
import manosunidasuy.proyectoasurs3.exceptions.ReservaNoEncontradaException;
import manosunidasuy.proyectoasurs3.filters.ReservaEspacioRepositoryCustom;
import manosunidasuy.proyectoasurs3.mapper.ReservaEspacioMapper;
import manosunidasuy.proyectoasurs3.model.Espacio;
import manosunidasuy.proyectoasurs3.model.ReservaEspacio;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.EspacioRepository;
import manosunidasuy.proyectoasurs3.repository.ReservaEspacioRepository;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import manosunidasuy.proyectoasurs3.validaciones.ReservaEspacioValidar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReservaEspacioService {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private ReservaEspacioRepository reservaEspacioRepository;

    @Autowired
    private ReservaEspacioRepositoryCustom reservaEspacioRepositoryCustom;


    @Autowired
    private EspacioRepository espacioRepository;

    @Autowired
    private ReservaEspacioMapper reservaEspacioMapper;
    @Autowired
    private UsuarioHeader usuarioHeader;

    @Transactional //para poder ejecutar entityManager.
    public ReservaEspacioResponseDTO crearReserva(ReservaEspacioRequestDTO dto) {

        // Para obtener el correo del usuario extrayendolo desde el token.
        Usuario usuario = usuarioHeader.obtenerUsuarioHeader();

        Espacio espacio = espacioRepository.findById(dto.getId_espacio())
                .orElseThrow(() -> new EspacioNoEncontradoException("Espacio no encontrado con ID: " + dto.getId_espacio()));

        //Validacion que el importe pagado no sea negativo.
        ReservaEspacioValidar.validarImpPagadoNoNegativo(dto.getImp_pagado());

        //Validacion de fecha futura.
        ReservaEspacioValidar.validarFechaFutura(dto.getFecha_reserva());


        //Validacion si el espacio esta activo o no.
        ReservaEspacioValidar.validarEspacioActivo(espacio);

        //Validación de capacidad espacio y cantidad_personas de la reserva
        ReservaEspacioValidar.validarCapacidad(
                espacio,
                dto.getCantidad_personas()   // Lombok @Data genera getCantidad_personas()
        );

        //Validacion de Reserva con mismos datos no duplicada.
        ReservaEspacioValidar.validarNoDuplicado(
                reservaEspacioRepository,
                espacio,
                dto.getFecha_reserva(),
                dto.getHora_reserva(),
                dto.getDuracion()
        );

        //Validacion de solapamiento en caso de que dos reservas se superpongan en dia,hora y duracion.
        ReservaEspacioValidar.validarSolapamiento(
                reservaEspacioRepository,
                espacio,
                dto.getFecha_reserva(),
                dto.getHora_reserva(),
                dto.getDuracion()
        );

        BigDecimal importe = ReservaEspacioValidar
                .calcularCostoActividad(usuario, espacio, dto.getDuracion());

        ReservaEspacioValidar.validarImpAPagarMinimo(dto.getImp_pagado(), importe);

        ReservaEspacioValidar.validarImpPagadoMaximo(dto.getImp_pagado(), importe);

        ReservaEspacio reservaEspacio = reservaEspacioMapper.requestAReservaEspacio(dto);
        reservaEspacio.setImp_a_pagar(importe);
        reservaEspacio.setUsuario(usuario);
        reservaEspacio.setEspacio(espacio);
        reservaEspacio.setResCancelada(false);
        reservaEspacio.setFec_pago_senia(LocalDate.now());

        //Si el saldo pendiente es 0 se confirma y asigna fecha y hora de la reserva.
        ReservaEspacioValidar.asignarConfirmacionSiPagadoCompleto(reservaEspacio);

        reservaEspacio = reservaEspacioRepository.save(reservaEspacio);

        // Se hace un refresh del objeto persistido para traer los valores generados automáticamente.
        reservaEspacio = reservaEspacioRepository.saveAndFlush(reservaEspacio);
        entityManager.refresh(reservaEspacio);

        return reservaEspacioMapper.reservaADTO(reservaEspacio);
    }


    public void cancelarReserva(Long idReserva) {
        Usuario user = usuarioHeader.obtenerUsuarioHeader();

        ReservaEspacio reserva = reservaEspacioRepository.findById(idReserva)
                .orElseThrow(() -> new ReservaNoEncontradaException(
                        "El ID de la reserva a cancelar es inválido"));

        boolean esAdminLike =
                user.getTipoUsuario() == TipoUsuario.ADMIN ||
                        user.getTipoUsuario() == TipoUsuario.AUXILIAR_ADMINISTRATIVO;

        // Si NO es admin/auxiliar, solo puede cancelar reservas propias
        if (!esAdminLike) {
            if (reserva.getUsuario() == null ||
                    reserva.getUsuario().getId() != user.getId()) {
                throw new ReservaNoEncontradaException(
                        "No se encontró la reserva");
            }
        }

        reserva.setResCancelada(true);
        reservaEspacioRepository.save(reserva);
    }

    @Transactional
    public ReservaEspacioResponseDTO abonarReserva(Long idReserva, BigDecimal monto) {

        ReservaEspacio reserva = reservaEspacioRepository.findById(idReserva)
                .orElseThrow(() -> new ReservaNoEncontradaException("Reserva no encontrada con ID: " + idReserva));

        //El importe a abonar no puede ser negativo
        ReservaEspacioValidar.validarImpPagadoNoNegativo(monto);

        BigDecimal totalAbonado = reserva.getImp_pagado().add(monto);
        ReservaEspacioValidar.validarImpPagadoMaximo(totalAbonado, reserva.getImp_a_pagar());
        reserva.setImp_pagado(totalAbonado);
        ReservaEspacioValidar.asignarConfirmacionSiPagadoCompleto(reserva);

        reserva = reservaEspacioRepository.saveAndFlush(reserva);
        entityManager.refresh(reserva);

        return reservaEspacioMapper.reservaADTO(reserva);
    }

    public ReservaEstadoResponse modificarReserva(Long id) {
        Optional<ReservaEspacio> reservaEspacio = reservaEspacioRepository.findById(id);
        if (reservaEspacio.isEmpty()) {
            throw new ReservaNoEncontradaException("No se encontro ninguna reserva con ese id...");
        }
        if (!reservaEspacio.get().getResCancelada()) {
            throw new ReservaNoActivaException("La reserva seleccionada no se encuentra activa");
        }
        reservaEspacio.get().setResCancelada(false);
        return reservaEspacioMapper.reservaAEstadoResp(reservaEspacioRepository.save(reservaEspacio.get()));
    }

    public List<?> listarReservasPorFiltros(
            Boolean resCancelada,
            LocalDate fechaDesde,
            LocalDate fechaHasta,
            List<Integer> espaciosIds
    ) {
        // Usuario actual desde el token
        Usuario user = usuarioHeader.obtenerUsuarioHeader();

        //  todas las reservas que matchean los filtros
        List<ReservaEspacio> entidades =
                reservaEspacioRepositoryCustom.buscarPorFiltrosReservas(
                        resCancelada, fechaDesde, fechaHasta, espaciosIds
                );

        // Admin y Auxiliar - Todas las reservas
        boolean esAdminLike =
                user.getTipoUsuario() == TipoUsuario.ADMIN ||
                        user.getTipoUsuario() == TipoUsuario.AUXILIAR_ADMINISTRATIVO;

        if (esAdminLike) {
            return entidades.stream()
                    .map(reservaEspacioMapper::reservaAAdminDTO)
                    .collect(Collectors.toList());
        }

        // Socio / No socio  ven sus propias reservas
        long idUsuario = user.getId();

        List<ReservaEspacio> propias = entidades.stream()
                .filter(r -> r.getUsuario() != null
                        && r.getUsuario().getId() == idUsuario)
                .collect(Collectors.toList());

        return propias.stream()
                .map(reservaEspacioMapper::reservaADTO)
                .collect(Collectors.toList());
    }
}