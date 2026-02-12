package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name= "perfiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Perfil {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_perfil", nullable = false)
    private int id;

    @Column(name="nom_perfil", nullable = false)
    private String nombre;

    @Column(name="des_perfil", nullable = false)
    private String descripcion;

    @Column(name = "per_estado", nullable = false)
    private Boolean estado;

}
