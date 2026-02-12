package manosunidasuy.proyectoasurs3.dto.usuario.admin;

import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoDocumento;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;

import java.time.LocalDate;

@Data
public class UsuarioResponseAdmin {
    private long id;
    private String priNombre;
    private String segNombre;
    private String priApellido;
    private String segApellido;
    private TipoDocumento tipoDocumento;
    private String documento;
    private LocalDate fechaNacimiento;
    private TipoUsuario tipoUsuario;
    private String correo;
    private boolean estado;

    // Lo necesario para UsuarioModificarAdmin
    private int id_pais;
    private int id_departamento;
    private int id_ciudad;
    private String calle;
    private String nroPuerta;
    private String codPostal;
}