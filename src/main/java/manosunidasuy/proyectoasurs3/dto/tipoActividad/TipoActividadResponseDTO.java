package manosunidasuy.proyectoasurs3.dto.tipoActividad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TipoActividadResponseDTO {
    private int id;
    @Schema(name = "Nombre tipo de Actividad")
    private String tipo_act_nombre;
    @Schema(name = "Descripción tipo de Actividad")
    private String tipo_act_descripcion;
    @Schema(name = "Estado")
    private Boolean estado;
}
