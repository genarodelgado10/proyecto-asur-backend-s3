package manosunidasuy.proyectoasurs3.dto.subcomision;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SubcomisionResponse {
    @NotBlank
    private String nombre;
    @NotBlank
    private String descripcion;
}
