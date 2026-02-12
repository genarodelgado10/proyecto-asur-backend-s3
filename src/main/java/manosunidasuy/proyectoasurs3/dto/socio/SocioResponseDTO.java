package manosunidasuy.proyectoasurs3.dto.socio;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class SocioResponseDTO {

    @Schema(description = "Categoría del socio", example = "Honorario")
    private String categoria;

    @Schema(description = "Indica si el socio tiene dificultad auditiva", example = "true")
    private Boolean dificultadAuditiva;

    @Schema(description = "Indica si el socio conoce lengua de señas", example = "true")
    private Boolean lenguaSenas;

    private Long idUsuario;

    @Schema(description = "ID de la subcomisión a la que pertenece el socio (puede ser null)", example = "3", nullable = true)
    private Integer idSubcomision;
}
