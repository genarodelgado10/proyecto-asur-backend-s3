package manosunidasuy.proyectoasurs3.dto.tipoActividad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TipoActividadResponseDelete {
    @Schema(name = "Nombre tipo de Actividad")
    private String tipo_act_nombre;
    @Schema(name = "Fecha de baja")
    private LocalDate fec_baja;
    @Schema(name = "Razón de baja")
    private String raz_baja;
    @Schema(name = "Comentario")
    private String comentario;

}