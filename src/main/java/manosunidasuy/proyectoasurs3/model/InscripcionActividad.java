package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Timestamp;

@Entity
@Table(name = "inscripcion_actividades")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class InscripcionActividad {

    @EmbeddedId
    private usuarioActividadIdPK id;
    @Column(name = "fec_inscripcion")
    private Timestamp fechaInscripcion;
    @Column(name = "ins_cancelada")
    private Boolean insCancelada;

    @ManyToOne
    @MapsId("idUsuario")
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @MapsId("idActividad")
    @JoinColumn(name = "id_actividad")
    private Actividad actividad;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class usuarioActividadIdPK implements Serializable {
        @Column(name = "id_usuario")
        private Long idUsuario;
        @Column(name = "id_actividad")
        private Long idActividad;
    }
}
