package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "actividades")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Actividad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_actividad", nullable = false)
    private Long id;

    @Column(name = "actividad_nom", nullable = false)
    private String nombre;

    @Column(name = "actividad_des", nullable = false)
    private String descripcion;

    @Column(name = "objetivo", nullable = false)
    private String objetivo;

    @Column(name = "fec_actividad", nullable = false)
    private LocalDate fechaActividad;

    @Column(name = "hora_activdad", nullable = false)
    private LocalTime horaActividad;

    @Column(name = "duracion", nullable = false)
    private Integer duracion;

    @Column(name = "inscripcion", nullable = false)
    private Boolean inscripcion;

    @Column(name = "costo", nullable = false)
    private int costo;

    @Column(name = "fec_inscripcion", nullable = false)
    private LocalDate fechaInscripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_pago")
    private TipoCobro formaPago;

    @Column(name = "act_observaciones", nullable = false)
    private String observaciones;

    @Column(name = "act_estado")
    private Boolean estado;

    @ManyToOne
    @JoinColumn(name = "id_tipo_actividad")
    private TipoActividad tipoActividad;

    @ManyToOne
    @JoinColumn(name = "id_espacio")
    private Espacio espacio;

    @ManyToOne
    @JoinColumn(name = "id_aux_administrativo")
    private Usuario usuario;


}
