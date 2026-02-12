package manosunidasuy.proyectoasurs3.dto.actividad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.model.TipoActividad;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ActividadRequestDTO {
    @NotBlank
    @Schema(description = "Nombre actividad", example = "Futbol")
    private String nombre;
    @NotBlank
    @Schema(description = "Descripcion actividad", example = "Partidos de Futbol")
    private String descripcion;
    @NotBlank
    @Schema(description = "Objetivo actividad", example = "Pasar el rato")
    private String objetivo;
    @NotNull
    @Schema(description = "Fecha actividad", example = "2025-10-11")
    private LocalDate fec_actividad;
    @NotNull
    @Schema(description = "Hora actividad", example = "18:00")
    private LocalTime horaActividad;
    @Min(value = 0)
    @Schema(description = "Duración actividad", example = "2")
    private Integer duracion;
    @NotNull
    @Schema(description = "Requiere inscripción", example = "true")
    private Boolean inscripcion;

    @Schema(description = "Fecha apertura inscripción", example = "2025-08-01")
    private LocalDate fecha_apertura;
    @Min(value = 0)
    @Schema(description = "Costo actividad", example = "150")
    private int costo;
    @NotNull
    @Schema(description = "Tipo de pago", example = "EFECTIVO")
    private TipoCobro tipo_pago;

    @Schema(description = "Observaciones", example = "Para niños y adolescentes")
    private String observaciones;
    @NotNull
    @Schema(description = "ID Tipo de actividad", example = "1")
    private int tipoActividad;
    @NotNull
    @Schema(description = "ID Espacio", example = "1")
    private int espacio;
}
