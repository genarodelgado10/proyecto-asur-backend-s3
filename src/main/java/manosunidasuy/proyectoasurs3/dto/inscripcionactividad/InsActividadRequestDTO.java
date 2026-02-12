package manosunidasuy.proyectoasurs3.dto.inscripcionactividad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InsActividadRequestDTO {

    @NotNull
    @Schema(description = "ID de la actividad a la que se desea inscribir", example = "1")
    private Long idActividad;
}
