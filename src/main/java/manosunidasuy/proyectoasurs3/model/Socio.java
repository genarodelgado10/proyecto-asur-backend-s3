package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "socios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_socio")
    private Integer id;

    @Column(name = "cat_socio", nullable = false)
    private String categoria;

    @Column(name = "dif_auditiva", nullable = false)
    private Boolean dificultadAuditiva;

    @Column(name = "len_sena", nullable = false)
    private Boolean lenguaSenas;

    @OneToOne
    @JoinColumn(name = "id_usuario", unique = true)
    private Usuario usuario;


    @ManyToOne
    @JoinColumn(name = "id_subcomision", nullable = true)
    private Subcomision subcomision;
}
