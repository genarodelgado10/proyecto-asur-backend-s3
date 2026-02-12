package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.actividad.*;
import manosunidasuy.proyectoasurs3.dto.actividad.admin.ActividadResponseAdmin;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.exceptions.EspacioNoEncontradoException;
import manosunidasuy.proyectoasurs3.exceptions.TipoActividadNoEncontradaException;
import manosunidasuy.proyectoasurs3.model.Actividad;
import manosunidasuy.proyectoasurs3.repository.ActividadRepository;
import manosunidasuy.proyectoasurs3.repository.EspacioRepository;
import manosunidasuy.proyectoasurs3.repository.TipoActividadRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ActividadMapper {

    private final TipoActividadRepository tipoActividadRepository;
    private final EspacioRepository espacioRepository;

    public ActividadMapper(TipoActividadRepository tipoActividadRepository, EspacioRepository espacioRepository, UsuarioRepository usuarioRepository) {
        this.tipoActividadRepository = tipoActividadRepository;
        this.espacioRepository = espacioRepository;
    }

    public Actividad requestAActividad(ActividadRequestDTO dto) {
        Actividad actividad = new Actividad();
        actividad.setNombre(dto.getNombre());
        actividad.setDescripcion(dto.getDescripcion());
        actividad.setObjetivo(dto.getObjetivo());
        actividad.setFechaActividad(dto.getFec_actividad());
        actividad.setHoraActividad(dto.getHoraActividad());
        actividad.setDuracion(dto.getDuracion());
        actividad.setInscripcion(dto.getInscripcion());
        actividad.setFechaInscripcion(dto.getFecha_apertura());
        actividad.setCosto(dto.getCosto());
        actividad.setFormaPago(dto.getTipo_pago());
        actividad.setObservaciones(dto.getObservaciones());
        actividad.setTipoActividad(tipoActividadRepository.findById(dto.getTipoActividad())
                        .orElseThrow(() -> new TipoActividadNoEncontradaException("Tipo de actividad no encontrado")));
        actividad.setEspacio(espacioRepository.findById(dto.getEspacio())
                .orElseThrow(() -> new EspacioNoEncontradoException("Espacio no encontrado")));
        return actividad;
    }

    public ActividadResponseDTO actividadADTO(Actividad actividad) {
        ActividadResponseDTO dto = new ActividadResponseDTO();
        dto.setNombre(actividad.getNombre());
        dto.setDescripcion(actividad.getDescripcion());
        dto.setObjetivo(actividad.getObjetivo());
        dto.setFecha(actividad.getFechaActividad());
        dto.setHora(actividad.getHoraActividad());
        dto.setDuracion(actividad.getDuracion());
        dto.setIncripcion(actividad.getInscripcion());
        dto.setCosto(actividad.getCosto());
        dto.setTipoPago(actividad.getFormaPago());
        dto.setFechaInscripcion(actividad.getFechaInscripcion());
        dto.setObservaciones(actividad.getObservaciones());
        dto.setIdTipoActividad(actividad.getTipoActividad().getId());
        dto.setIdEspacio(actividad.getEspacio().getId());
        dto.setIdUsuario(actividad.getUsuario().getId());
        dto.setEstado(actividad.getEstado());
        return dto;
    }

    public ActividadResponseAdmin actividadAAdminDTO(Actividad actividad){
        return ActividadResponseAdmin.builder()
                .id(actividad.getId())
                .nombre(actividad.getNombre())
                .descripcion(actividad.getDescripcion())
                .objetivo(actividad.getObjetivo())
                .fecha(actividad.getFechaActividad())
                .hora(actividad.getHoraActividad())
                .duracion(actividad.getDuracion())
                .inscripcion(actividad.getInscripcion())
                .costo(actividad.getCosto())
                .fechaInscripcion(actividad.getFechaInscripcion())
                .tipoPago(actividad.getFormaPago())
                .observaciones(actividad.getObservaciones())
                .estado(actividad.getEstado())
                .idTipoActividad(actividad.getTipoActividad().getId())
                .idEspacio(actividad.getEspacio().getId())
                .idUsuario(actividad.getUsuario().getId())
                .build();
    }
    public IdActividadDTO idActividadDTO(Actividad actividad){
        return IdActividadDTO.builder().idActividad(actividad.getId()).build();
    }

    public Actividad updateAActividad(ActividadRequestUpdate dto) {
        Actividad actividad = new Actividad();
        actividad.setDescripcion(dto.getDescripcion());
        actividad.setObjetivo(dto.getObjetivo());
        actividad.setFechaActividad(dto.getFec_actividad());
        actividad.setHoraActividad(dto.getHoraActividad());
        actividad.setDuracion(dto.getDuracion());
        actividad.setInscripcion(dto.getInscripcion());
        actividad.setFechaInscripcion(dto.getFecha_apertura());
        actividad.setCosto(dto.getCosto());
        actividad.setFormaPago(dto.getTipo_pago());
        actividad.setObservaciones(dto.getObservaciones());
        return actividad;
    }

    public ActividadResponseUpdate updateADTO(Actividad actividad) {
        ActividadResponseUpdate dto = new ActividadResponseUpdate();
        dto.setDescripcion(actividad.getDescripcion());
        dto.setObjetivo(actividad.getObjetivo());
        dto.setFecha(actividad.getFechaActividad());
        dto.setHora(actividad.getHoraActividad());
        dto.setDuracion(actividad.getDuracion());
        dto.setIncripcion(actividad.getInscripcion());
        dto.setCosto(actividad.getCosto());
        dto.setTipoPago(actividad.getFormaPago());
        dto.setFechaInscripcion(actividad.getFechaInscripcion());
        dto.setObservaciones(actividad.getObservaciones());
        dto.setIdEspacio(actividad.getEspacio().getId());
        dto.setIdTipoActividad(actividad.getTipoActividad().getId());
        dto.setEstado(actividad.getEstado());
        return dto;
    }

    public List<ActividadResponseDTO> filtroADTO(List<Actividad> actividades){
        List<ActividadResponseDTO> dtos = new ArrayList<>();
        for(Actividad actividad : actividades){
            dtos.add(actividadADTO(actividad));
        }
        return dtos;

    }
    public ActividadEstadoResponse actAEstadoResp(Actividad actividad){
        ActividadEstadoResponse actividadEstadoResponse = new ActividadEstadoResponse();
        actividadEstadoResponse.setId(actividad.getId());
        actividadEstadoResponse.setEstado(actividad.getEstado());
        return actividadEstadoResponse;
    }
}
