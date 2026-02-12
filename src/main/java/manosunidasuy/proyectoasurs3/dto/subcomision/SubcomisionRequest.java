package manosunidasuy.proyectoasurs3.dto.subcomision;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SubcomisionRequest {
    @NotBlank
    private String nombre;
    @NotBlank
    private String descripcion;
}
