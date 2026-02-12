package manosunidasuy.proyectoasurs3.dto.pais;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaisResponse {
    private int id;
    private String nombre;
}
