package manosunidasuy.proyectoasurs3.dto.socio.admin;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import manosunidasuy.proyectoasurs3.model.Subcomision;

@Data
@Builder
public class SocioResponseAdmin {
    private Integer id;
    private String categoria;
    private Boolean dificultadAuditiva;
    private Boolean lenguaSenas;
    private Long idUsuario;
    @Schema(nullable = true)
    private Integer idSubcomision;
}
