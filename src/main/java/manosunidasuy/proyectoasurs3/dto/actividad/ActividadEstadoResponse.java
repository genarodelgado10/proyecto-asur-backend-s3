package manosunidasuy.proyectoasurs3.dto.actividad;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ActividadEstadoResponse {
    private Long id;
    private boolean estado;
}
