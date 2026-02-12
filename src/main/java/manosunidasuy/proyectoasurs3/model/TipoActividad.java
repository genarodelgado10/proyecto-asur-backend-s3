package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name= "tipo_actividades")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoActividad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "id_tipo_actividad")
    private int id;

    @Column(name= "tipo_act_nombre")
    private String nombre;

    @Column(name = "tipo_act_descripcion")
    private String descripcion;

    @Column(name = "fec_baja")
    private LocalDate fecBaja;

    @Column(name = "raz_baja")
    private String razonBaja;

    @Column(name = "comentario")
    private String comentario;

    @Column(name = "tipo_act_estado")
    private Boolean estado;

}
