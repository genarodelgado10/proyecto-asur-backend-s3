package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "funcionalidades")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Funcionalidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_funcionalidad", nullable = false)
    private int id;

    @Column(name = "nom_funcionalidad", nullable = false, unique = true, length = 10)
    private String nombre;

    @Column(name = "des_funcionalidad", length = 50)
    private String descripcion;

    @Column(name = "fun_estado", nullable = false)
    private Boolean estado;
}

