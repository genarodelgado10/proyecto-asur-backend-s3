package manosunidasuy.proyectoasurs3.dto.ciudad;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CiudadResponse {
    private int id;
    private String nombre;
}
