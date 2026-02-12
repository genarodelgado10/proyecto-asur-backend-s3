package manosunidasuy.proyectoasurs3.dto.funcionalidad;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FuncionalidadResponseDTO {

    @Schema(description = "ID de la funcionalidad", example = "1")
    private int id;

    @Schema(description = "Nombre de la funcionalidad", example = "REPORTES")
    private String nombre;

    @Schema(description = "Descripción de la funcionalidad", example = "Acceso a generación de reportes")
    private String descripcion;

    @Schema(description = "Estado de la funcionalidad", example = "true")
    private Boolean estado;
}
