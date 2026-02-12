package manosunidasuy.proyectoasurs3.dto.funcionalidad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FuncionalidadRequestDTO {

    @NotBlank
    @Schema(description = "Nombre de la funcionalidad", example = "REPORTES")
    private String nombre;

    @Schema(description = "Descripción de la funcionalidad", example = "Acceso a generación de reportes")
    private String descripcion;

    @NotNull
    @Schema(description = "Estado de la funcionalidad", example = "false")
    private Boolean estado;
}
