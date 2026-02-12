package manosunidasuy.proyectoasurs3.dto.departamento;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DepartamentoResponse {
    private int id;
    private String nombre;
}
