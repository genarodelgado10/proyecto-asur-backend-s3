package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.inscripcionactividad.InsActividadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.inscripcionactividad.InsActividadResponseDTO;
import manosunidasuy.proyectoasurs3.model.Actividad;
import manosunidasuy.proyectoasurs3.model.InscripcionActividad;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class InsActividadMapper {
    public InscripcionActividad requestAInscripcionActividad(InsActividadRequestDTO dto, Long idUsuario, Actividad actividad) {
        InscripcionActividad.usuarioActividadIdPK idPK = new InscripcionActividad.usuarioActividadIdPK(idUsuario, dto.getIdActividad());

        return InscripcionActividad.builder()
                .id(idPK)
                .actividad(actividad)
                .fechaInscripcion(Timestamp.valueOf(LocalDateTime.now()))
                .insCancelada(false)
                .build();
    }

    public InsActividadResponseDTO inscripcionADTO(InscripcionActividad inscripcion) {
        InsActividadResponseDTO dto = new InsActividadResponseDTO();
        dto.setIdUsuario(inscripcion.getId().getIdUsuario());
        dto.setIdActividad(inscripcion.getId().getIdActividad());
        dto.setFechaInscripcion(inscripcion.getFechaInscripcion());
        dto.setInsCancelada(inscripcion.getInsCancelada());
        return dto;
    }

    public List<InsActividadResponseDTO> filtroADTO(List<InscripcionActividad> inscripciones){
        List<InsActividadResponseDTO> dtos = new ArrayList<>();
        for (InscripcionActividad inscripcion : inscripciones) {
            dtos.add(inscripcionADTO(inscripcion));
        }
        return dtos;
    }

}

