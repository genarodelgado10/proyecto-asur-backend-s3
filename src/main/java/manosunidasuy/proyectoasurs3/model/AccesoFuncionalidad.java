package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "acceso_funcionalidades")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccesoFuncionalidad {

    @EmbeddedId
    private AccesoFuncionalidadId id;

    @ManyToOne
    @MapsId("idPerfil")
    @JoinColumn(name = "id_perfil")
    private Perfil perfil;

    @ManyToOne
    @MapsId("idFuncionalidad")
    @JoinColumn(name = "id_funcionalidad")
    private Funcionalidad funcionalidad;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AccesoFuncionalidadId implements Serializable {

        @Column(name = "id_perfil")
        private Integer idPerfil;

        @Column(name = "id_funcionalidad")
        private Integer idFuncionalidad;
    }
}
