package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import manosunidasuy.proyectoasurs3.enums.TipoDocumento;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;

import java.time.LocalDate;

@Entity
@Table(name = "usuarios",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "correo"),
        @UniqueConstraint(columnNames = {"tipo_documento" , "documento"})
    })
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario", nullable = false)
    private long id;

    @Column(name = "pri_nombre",nullable = false)
    private String priNombre;

    @Column(name = "seg_nombre")
    private String segNombre;

    @Column(nullable = false)
    private String priApellido;

    @Column(nullable = false)
    private String segApellido;

    @Column(name = "tipo_doc", nullable = false)
    @Enumerated(EnumType.STRING) // Esto para que se registre el nombre del tipo de documento en bd
    private TipoDocumento tipoDocumento; //dato sensible

    @Column(name = "nro_documento",nullable = false)
    private String documento; // dato sensible

    @Column(name = "fec_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(nullable = false)
    private int id_pais; //cambiar para una id (tabla ya creada) // dato sensible

    @Column(nullable = false)
    private int id_departamento; //cambiar para una id (tabla ya creada) // dato sensible

    @Column(nullable = false)
    private int id_ciudad; //cambiar para una id (tabla ya creada) // dato sensible

    @Column(nullable = false)
    private String calle; // dato sensible

    @Column(name = "nro_puerta", nullable = false)
    private String nroPuerta; //dato sensible

    @Column(name = "cod_postal", nullable = false)
    private String codPostal; //dato sensible

    @Column(name = "tipo_usuario", nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoUsuario tipoUsuario;

    private Integer idPerfil;

    @Column(nullable = false)
    private String correo;

    @Column(name = "contrasena_hash",nullable = false)
    private String password; // dato sensible

    @Column(name = "usu_estado",nullable = false)
    private boolean estado; // dato sensible

    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY, optional = true)
    private Socio socio;

}
