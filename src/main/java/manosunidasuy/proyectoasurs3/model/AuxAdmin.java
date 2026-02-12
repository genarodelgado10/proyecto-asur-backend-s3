package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "aux_administrativos")
public class AuxAdmin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aux_administrativo", nullable = false)
    private int idAuxAdministrativo;
    @Column(name = "id_usuario", nullable = false)
    private int idUsuario;
}