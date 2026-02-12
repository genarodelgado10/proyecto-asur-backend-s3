package manosunidasuy.proyectoasurs3.dto.perfil;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class PerfilResponseDTO {
    @Schema(name = "Nombre Perfil")
    private String nom_perfil;
    @Schema(name = "Descripción Perfil")
    private String des_perfil;
    @Schema(name = "Estado")
    private Boolean estado;
}
