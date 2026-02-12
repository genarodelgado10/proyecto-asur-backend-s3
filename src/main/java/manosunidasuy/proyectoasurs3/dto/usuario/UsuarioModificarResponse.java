package manosunidasuy.proyectoasurs3.dto.usuario;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;

import java.time.LocalDate;

@Data
public class UsuarioModificarResponse {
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
    @Schema(name = "Pais")
    private int id_pais;
    @Schema(name = "Departamento")
    private int id_departamento;
    @Schema(name = "Ciudad")
    private int id_ciudad;
    @Schema(name = "Numero Puerta")
    private String nroPuerta;
    @Schema(name = "Codigo Postal")
    private String codPostal;
    private TipoUsuario tipoUsuario;
}
