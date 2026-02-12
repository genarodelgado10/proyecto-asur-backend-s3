package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import manosunidasuy.proyectoasurs3.enums.TipoTelefono;


@Entity
@Table(name = "telefonos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Telefono {
    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class TelefonoId implements java.io.Serializable {
        @Column(name = "id_usuario")
        private int idUsuario;

        @Column(name = "nro_telefono", length = 10)
        private String nroTelefono;

        @Enumerated(EnumType.STRING)
        @Column(name = "tipo_telefono")
        private TipoTelefono tipoTelefono;
    }

    @EmbeddedId
    private TelefonoId id;
}
