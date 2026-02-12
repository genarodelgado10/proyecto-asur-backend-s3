package manosunidasuy.proyectoasurs3.dto.actividad.admin;

import lombok.Builder;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.model.TipoActividad;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class ActividadResponseAdmin {
    private Long id;
    private String nombre;
    private String descripcion;
    private String objetivo;
    private LocalDate fecha;
    private LocalTime hora;
    private Integer duracion;
    private Boolean inscripcion;
    private int costo;
    private LocalDate fechaInscripcion;
    private TipoCobro tipoPago;
    private String observaciones;
    private Boolean estado;
    private int idTipoActividad;
    private int idEspacio;
    private Long idUsuario;
}
