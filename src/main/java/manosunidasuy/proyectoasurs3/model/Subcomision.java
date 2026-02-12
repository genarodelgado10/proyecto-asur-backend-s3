package manosunidasuy.proyectoasurs3.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "subcomisiones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Subcomision {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_subcomision")
    private Integer idSubcomision;

    @NotBlank
    @Column(name = "nom_subcomision")
    private String nombre;

    @NotBlank
    @Column(name = "des_subcomision")
    private String descripcion;


}