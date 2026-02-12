package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.inscripcionactividad.InsActividadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.inscripcionactividad.InsActividadResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.ActividadNoEncontradaException;
import manosunidasuy.proyectoasurs3.exceptions.InscripcionNoEncontradaException;
import manosunidasuy.proyectoasurs3.filters.InsActividadRepositoryCustom;
import manosunidasuy.proyectoasurs3.mapper.InsActividadMapper;
import manosunidasuy.proyectoasurs3.model.Actividad;
import manosunidasuy.proyectoasurs3.model.InscripcionActividad;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.ActividadRepository;
import manosunidasuy.proyectoasurs3.repository.InsActividadRepository;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import manosunidasuy.proyectoasurs3.validaciones.InsActividadValidar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class InsActividadService {
    @Autowired
    private InsActividadRepository insActividadRepository;
    @Autowired
    private ActividadRepository actividadRepository;
    @Autowired
    private InsActividadMapper insActividadMapper;
    @Autowired
    private InsActividadRepositoryCustom insActividadRepositoryCustom;
    @Autowired
    private UsuarioHeader usuarioHeader;

    public InsActividadResponseDTO crearInscripcion(InsActividadRequestDTO dto){
        InscripcionActividad inscripcionActividad;
        Usuario usuario = usuarioHeader.obtenerUsuarioHeader();
        Actividad actividad = actividadRepository.findById(dto.getIdActividad())
                .orElseThrow(() -> new ActividadNoEncontradaException("Actividad no encontrada"));

        InsActividadValidar.validarActividadNoPasada(actividad);
        InsActividadValidar.validarInscripcionDuplicada(usuario.getId(), dto.getIdActividad(), insActividadRepository);
        InsActividadValidar.validarNoSuperposicion(actividad, usuario.getId(), insActividadRepository);
        InsActividadValidar.validarRequiereInscripcion(actividad);
        InsActividadValidar.validarActividadActiva(actividad);
        InsActividadValidar.validarFechasInscripcion(actividad);

        Long id = usuario.getId();
        if(insActividadRepository.existsById_IdUsuarioAndId_IdActividad(id, actividad.getId())){
            inscripcionActividad = insActividadRepository.findByUsuarioIdAndId_IdActividad(id, actividad.getId());
            if (inscripcionActividad.getInsCancelada() == true) {
                inscripcionActividad.setInsCancelada(false);
            }
        } else {
            inscripcionActividad = insActividadMapper.requestAInscripcionActividad(dto, id, actividad);
            inscripcionActividad.setUsuario(usuario);
            inscripcionActividad.setActividad(actividad);
            if (inscripcionActividad.getInsCancelada() == null){
                inscripcionActividad.setInsCancelada(false);
            }
        }
        inscripcionActividad=insActividadRepository.save(inscripcionActividad);
        return insActividadMapper.inscripcionADTO(inscripcionActividad);
    }

    public List<InsActividadResponseDTO> listarInscripciones(LocalDate fechaInicial, LocalDate fechaFinal, Boolean cancelacion,
                                                                String nomActividades, String nomTipoActividad,Pageable pageable){
        return insActividadMapper.filtroADTO(insActividadRepositoryCustom.filtrarInscripciones(fechaInicial,fechaFinal,cancelacion,nomActividades,nomTipoActividad,pageable));
    }
    // Metodo para Admin y Aux
    public void eliminarInscripcion(InscripcionActividad.usuarioActividadIdPK id){
        Optional<InscripcionActividad> inscripcion=insActividadRepository.findById(id);
        if(inscripcion.isEmpty()){
            throw new InscripcionNoEncontradaException("Inscripcion no encontrada");
        }
        InsActividadValidar.validarInscripcionNoYaCancelada(inscripcion.get());
        InsActividadValidar.validarCancelacionActividadPasada(inscripcion.get());
        inscripcion.get().setInsCancelada(true);
        insActividadRepository.save(inscripcion.get());
    }
    // Metodo para eliminar inscripcion del usuario logueado
    public void eliminarInscripcionPropia(Long idActividad){
        Long idUsuario = usuarioHeader.obtenerUsuarioHeader().getId();
        InscripcionActividad.usuarioActividadIdPK idCompuesta = new InscripcionActividad.usuarioActividadIdPK(idUsuario, idActividad);
        
        Optional<InscripcionActividad> inscripcionActividad = insActividadRepository.findById(idCompuesta);
        if(inscripcionActividad.isEmpty()){
            throw new InscripcionNoEncontradaException("Inscripcion no encontrada");
        }
        InsActividadValidar.validarInscripcionNoYaCancelada(inscripcionActividad.get());
        InsActividadValidar.validarCancelacionActividadPasada(inscripcionActividad.get());
        inscripcionActividad.get().setInsCancelada(true);
        insActividadRepository.save(inscripcionActividad.get());
    }

}
