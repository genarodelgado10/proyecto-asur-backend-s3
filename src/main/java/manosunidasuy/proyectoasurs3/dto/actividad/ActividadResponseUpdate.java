package manosunidasuy.proyectoasurs3.dto.actividad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ActividadResponseUpdate {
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
    @Schema(name = "Costo actividad")
    private int costo;
    @Schema(name = "Fecha inscripción")
    private LocalDate fechaInscripcion;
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
