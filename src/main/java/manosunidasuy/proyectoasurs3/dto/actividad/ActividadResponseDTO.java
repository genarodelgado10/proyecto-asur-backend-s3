package manosunidasuy.proyectoasurs3.dto.actividad;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ActividadResponseDTO {
    @Schema(hidden = true)
    @JsonIgnore
    private int id;
    @Schema(name = "Nombre actividad")
    private String nombre;
    @Schema(name = "Descripción actividad")
    private String descripcion;
    @Schema(name = "Objetivo")
    private String objetivo;
    @Schema(name = "Fecha actividad")
    private LocalDate fecha;
    @Schema(name = "Hora actividad")
    private LocalTime hora;
    @Schema(name = "Duración")
    private Integer duracion;
    @Schema(name = "Incripción")
    private Boolean incripcion;
    @Schema(name = "Fecha inscripción")
    private LocalDate fechaInscripcion;
    @Schema(name = "Costo actividad")
    private int costo;
    @Schema(name = "Tipo de pago")
    private TipoCobro tipoPago;
    @Schema(name = "Observaciones")
    private String observaciones;
    @Schema(name = "ID Tipo actividad")
    private int idTipoActividad;
    @Schema(name = "ID Espacio")
    private int idEspacio;
    @Schema(name = "ID Usuario")
    private Long idUsuario;
    @Schema(name = "Estado")
    private Boolean estado;
}
