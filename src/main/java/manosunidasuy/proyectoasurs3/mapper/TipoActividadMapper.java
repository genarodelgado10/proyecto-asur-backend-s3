package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.tipoActividad.TipoActEstadoResponse;
import manosunidasuy.proyectoasurs3.dto.tipoActividad.TipoActividadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.tipoActividad.TipoActividadResponseDTO;
import manosunidasuy.proyectoasurs3.dto.tipoActividad.admin.TipoActResponseAdmin;
import manosunidasuy.proyectoasurs3.model.TipoActividad;
import org.springframework.stereotype.Component;

@Component
public class TipoActividadMapper {
    public TipoActividad requestToTipoAct(TipoActividadRequestDTO dto) {
        TipoActividad tipoAct = new TipoActividad();
        tipoAct.setNombre(dto.getTipo_act_nombre());
        tipoAct.setDescripcion(dto.getTipo_act_descripcion());
        return tipoAct;
    }

    public TipoActividadResponseDTO tipoActToPerfil(TipoActividad tipoAct) {
        TipoActividadResponseDTO dto = new TipoActividadResponseDTO();
        dto.setTipo_act_nombre(tipoAct.getNombre());
        dto.setTipo_act_descripcion(tipoAct.getDescripcion());
        dto.setId(tipoAct.getId());
        dto.setEstado(tipoAct.getEstado());
        return dto;
    }

    public TipoActResponseAdmin tipoActAAdmin(TipoActividad tipoActividad){
        return TipoActResponseAdmin.builder()
                .id(tipoActividad.getId())
                .tipo_act_nombre(tipoActividad.getNombre())
                .descripcion(tipoActividad.getDescripcion())
                .fecBaja(tipoActividad.getFecBaja() != null ? tipoActividad.getFecBaja() : null)
                .razonBaja(tipoActividad.getRazonBaja() != null ? tipoActividad.getRazonBaja() : null)
                .comentario(tipoActividad.getComentario() != null ? tipoActividad.getComentario() : null)
                .estado(tipoActividad.getEstado())
                .build();
    }

    public TipoActEstadoResponse tipoActAEstadoResp(TipoActividad tipoAct){
        TipoActEstadoResponse tipoActEstadoResponse = new TipoActEstadoResponse();
        tipoActEstadoResponse.setId(tipoAct.getId());
        tipoActEstadoResponse.setEstado(tipoAct.getEstado());
        return tipoActEstadoResponse;
    }
}
