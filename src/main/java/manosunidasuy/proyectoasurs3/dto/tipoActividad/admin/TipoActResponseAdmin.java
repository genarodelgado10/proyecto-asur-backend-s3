package manosunidasuy.proyectoasurs3.dto.tipoActividad.admin;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class TipoActResponseAdmin {
    private int id;
    private String tipo_act_nombre;
    private String descripcion;

    @Schema(nullable = true)
    private LocalDate fecBaja;
    @Schema(nullable = true)
    private String razonBaja;
    @Schema(nullable = true)
    private String comentario;

    private Boolean estado;
}
