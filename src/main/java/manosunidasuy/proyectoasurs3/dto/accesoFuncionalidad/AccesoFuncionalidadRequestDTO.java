package manosunidasuy.proyectoasurs3.dto.accesoFuncionalidad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccesoFuncionalidadRequestDTO {

    @NotNull
    @Schema(description = "ID del perfil", example = "1")
    private int idPerfil;

    @NotNull
    @Schema(description = "ID de la funcionalidad", example = "2")
    private int idFuncionalidad;
}

