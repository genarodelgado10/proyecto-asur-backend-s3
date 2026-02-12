package manosunidasuy.proyectoasurs3.dto.perfil.admin;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PerfilResponseAdmin {
    private Integer id;
    private String nombre;
    private String descripcion;
    private Boolean estado;
}
