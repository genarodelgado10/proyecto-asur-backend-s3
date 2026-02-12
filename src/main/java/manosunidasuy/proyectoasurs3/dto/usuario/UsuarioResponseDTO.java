package manosunidasuy.proyectoasurs3.dto.usuario;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoDocumento;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;

import java.time.LocalDate;

@Data
public class UsuarioResponseDTO {

    @Schema(name = "Primer nombre")
    private String priNombre;

    @Schema(name = "Segundo nombre")
    private String segNombre;

    @Schema(name = "Primer apellido")
    private String priApellido;

    @Schema(name = "Segundo apellido")
    private String segApellido;

    @Schema(name = "Fecha de Nacimiento")
    private LocalDate fechaNacimiento;

    @Schema(name = "Tipo de usuario")
    private TipoUsuario tipoUsuario;

    @Schema(name = "Correo")
    private String correo;

    @Schema(name = "Estado")
    private boolean estado;

    @Schema(name = "ID País")
    private Integer id_pais;

    @Schema(name = "ID Departamento")
    private Integer id_departamento;

    @Schema(name = "ID Ciudad")
    private Integer id_ciudad;

    @Schema(name = "Calle")
    private String calle;

    @Schema(name = "Número de Puerta")
    private String nroPuerta;

    @Schema(name = "Código Postal")
    private String codPostal;

    private TipoDocumento tipoDocumento;
    private String documento;

    @Schema(name = "ID Usuario")
    private Long idUsuario;
}