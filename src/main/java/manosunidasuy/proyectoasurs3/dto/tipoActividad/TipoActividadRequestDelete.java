package manosunidasuy.proyectoasurs3.dto.tipoActividad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TipoActividadRequestDelete {

    @NotBlank
    @Schema(description = "Fecha de baja tipo de Actividad",
            example = "2025-11-04")
    private LocalDate fec_baja;

    @NotBlank
    @Schema(description = "Razón por la que se da de baja",
            example = "Ya no se harán este tipo de actividades"
    )
    private String raz_baja;

    @NotBlank
    @Schema(description = "Comentarios",
            example = "Este tipo de actividad ya no es compatible")
    private String comentario;
}
