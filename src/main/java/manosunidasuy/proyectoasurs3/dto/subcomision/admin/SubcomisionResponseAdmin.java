package manosunidasuy.proyectoasurs3.dto.subcomision.admin;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SubcomisionResponseAdmin {
    private int id;
    private String nombre;
    private String descripcion;
}
