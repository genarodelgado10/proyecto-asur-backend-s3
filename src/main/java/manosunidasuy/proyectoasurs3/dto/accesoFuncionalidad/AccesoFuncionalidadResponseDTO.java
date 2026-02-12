package manosunidasuy.proyectoasurs3.dto.accesoFuncionalidad;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilResponseDTO;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccesoFuncionalidadResponseDTO {

    @Schema(description = "Perfil asociado al acceso")
    private PerfilResponseDTO perfil;

    @Schema(description = "Funcionalidad asociada al acceso")
    private FuncionalidadResponseDTO funcionalidad;
}
