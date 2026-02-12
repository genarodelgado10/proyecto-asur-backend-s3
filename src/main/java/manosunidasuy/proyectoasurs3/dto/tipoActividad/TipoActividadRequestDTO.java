package manosunidasuy.proyectoasurs3.dto.tipoActividad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TipoActividadRequestDTO {
    @NotBlank
    @Schema(description = "Nombre tipo de Actividad",
            example = "Charlas")
    private String tipo_act_nombre;

    @NotBlank
    @Schema(description = "Descripción tipo de Actividad",
            example = "Reuniones informativas o educativas con uno o más expositores")
    private String tipo_act_descripcion;


}
