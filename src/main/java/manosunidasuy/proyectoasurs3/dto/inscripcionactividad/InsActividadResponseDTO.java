package manosunidasuy.proyectoasurs3.dto.inscripcionactividad;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.sql.Timestamp;

@Data
public class InsActividadResponseDTO {
    @Schema(description = "ID del usuario", example = "5")
    private Long idUsuario;

    @Schema(description = "ID de la actividad", example = "2")
    private Long idActividad;

    @Schema(description = "Fecha de inscripción", example = "2025-06-25T15:00:00")
    private Timestamp fechaInscripcion;

    @Schema(description = "Indica si la inscripción fue cancelada", example = "false")
    private Boolean insCancelada;
}

