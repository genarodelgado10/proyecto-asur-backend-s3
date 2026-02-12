package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.espacio.EspacioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.espacio.EspacioResponseDTO;
import manosunidasuy.proyectoasurs3.dto.espacio.EspacioUpdateRequestDTO;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.exceptions.ActivarEspacioException;
import manosunidasuy.proyectoasurs3.exceptions.EspacioReservadoException;
import manosunidasuy.proyectoasurs3.exceptions.IdEspacioNoExistenteException;
import manosunidasuy.proyectoasurs3.filters.EspacioRepositoryCustom;
import manosunidasuy.proyectoasurs3.mapper.EspacioMapper;
import manosunidasuy.proyectoasurs3.model.Espacio;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.ActividadRepository;
import manosunidasuy.proyectoasurs3.repository.EspacioRepository;
import manosunidasuy.proyectoasurs3.repository.ReservaEspacioRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.validaciones.EspacioValidar;
import manosunidasuy.proyectoasurs3.validaciones.ValidarCampos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EspacioService {

    @Autowired
    private ReservaEspacioRepository reservaEspacioRepository;

    @Autowired
    private ActividadRepository actividadRepository;

    @Autowired
    private EspacioRepository espacioRepository;

    @Autowired
    private EspacioMapper espacioMapper;

    @Autowired
    private EspacioRepositoryCustom espacioRepositoryCustom;
    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<?> listarEspaciosPorFiltros(Boolean estado, String nombre, int pageNumber, int pageSize) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Optional<Usuario> user = usuarioRepository.findByCorreo(auth.getName());
        if (user.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado");
        }
        List<Espacio> espacios = espacioRepositoryCustom
                .filterEspacios(estado,nombre,pageNumber,pageSize);
        if(user.get().getTipoUsuario() == TipoUsuario.ADMIN){
            return espacios.stream()
                    .map(espacioMapper::espacioAAdminDTO)
                    .collect(Collectors.toList());
        } else {
            return espacios.stream()
                    .map(espacioMapper::espacioADTO)
                    .collect(Collectors.toList());
        }
    }
    public EspacioResponseDTO obtenerEspPorID(Integer id){
        Optional<Espacio> espacio = espacioRepository.findById(id);
        return espacioMapper.espacioADTO(espacio.get());
    }

    //Crear Espacio
    public EspacioResponseDTO crearEspacio(EspacioRequestDTO dto) {
        EspacioValidar.validarPreciosSocioNoSocio(dto.getPrecio_no_socio(), dto.getPrecio_socio());
        ValidarCampos.validarCampos(dto);
        Espacio espacio = espacioMapper.requestAEspacio(dto);
        if (espacio.getEstado() == null) {
            espacio.setEstado(false);
        }
        espacio = espacioRepository.save(espacio);
        return espacioMapper.espacioADTO(espacio);
    }

//Actualizar Espacio
    public EspacioResponseDTO actualizarEspacio(int id, EspacioUpdateRequestDTO dto) {
        EspacioValidar.validarPreciosSocioNoSocio(dto.getPrecio_no_socio(), dto.getPrecio_socio());
        ValidarCampos.validarCampos(dto);
        return espacioRepository.findById(id)
                .map(espacio -> {
            espacioMapper.requestAEspacioUpdate(dto, espacio);

            Espacio guardado = espacioRepository.save(espacio);
            return espacioMapper.espacioADTO(guardado);
                })
                .orElseThrow(IdEspacioNoExistenteException::new);
    }

//Eliminar Espacio
    public void eliminarEspacio(int id){
    Espacio espacio = espacioRepository.findById(id)
            .orElseThrow(IdEspacioNoExistenteException::new);
      if(reservaEspacioRepository.existsByEspacio(espacio)){
          throw new EspacioReservadoException("No se puede dar de baja: el espacio tiene reservas activas.");
      }
        LocalDate fechaActual = LocalDate.now();
      if(actividadRepository.existeActividadConInscripcionIniciada(espacio,fechaActual)){
          throw new EspacioReservadoException("No se puede dar de baja: ya inició la inscripción de una actividad.");
      }
      espacio.setEstado(false);
      espacioRepository.save(espacio);
    }



    public EspacioResponseDTO activarEspacio(int id) {
        Espacio espacio = espacioRepository.findById(id)
                .orElseThrow(IdEspacioNoExistenteException::new);

        if (Boolean.TRUE.equals(espacio.getEstado())) {
            throw new ActivarEspacioException(String.format("El espacio «%s» (id=%d) ya está activo.",
                    espacio.getNombre(), espacio.getId()));
        }

        espacio.setEstado(true);
        Espacio guardado = espacioRepository.save(espacio);
        return espacioMapper.espacioADTO(guardado);
    }


    public List<EspacioResponseDTO> listarEspaciosActivosParaReserva() {
        // NO mires el rol, este listado es el mismo para todos
        List<Espacio> activos = espacioRepository.findByEstadoTrueOrderByNombreAsc();

        return activos.stream()
                .map(espacioMapper::espacioADTO)   // o un mapper específico si querés
                .collect(Collectors.toList());
    }

}



