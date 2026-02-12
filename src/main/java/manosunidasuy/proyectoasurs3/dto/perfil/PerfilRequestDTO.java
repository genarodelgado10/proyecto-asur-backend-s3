package manosunidasuy.proyectoasurs3.dto.perfil;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PerfilRequestDTO {
    @NotBlank
    @Schema(description = "Nombre perfil", example = "Socio")
    private String nom_perfil;

    @NotBlank
    @Schema(description = "Descripción perfil", example = "Datos del socio registrados en la asociación.")
    private String des_perfil;
}
