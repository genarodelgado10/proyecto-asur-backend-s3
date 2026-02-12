package manosunidasuy.proyectoasurs3.dto.usuario;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoDocumento;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.validaciones.ValidarPassword;

import java.time.LocalDate;

@Data
public class UsuarioRequestDTO {

    @NotBlank(message = "El primer nombre es obligatorio")
    @Size(max = 50, message = "El primer nombre no puede exceder 50 caracteres")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El primer nombre solo puede contener letras y espacios")
    @Schema(description = "Primer nombre", example = "Juan")
    private String priNombre;

    @Size(max = 50, message = "El segundo nombre no puede exceder 50 caracteres")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El segundo nombre solo puede contener letras y espacios")
    @Schema(description = "Segundo nombre", example = "Alberto")
    private String segNombre;

    @NotBlank(message = "El primer apellido es obligatorio")
    @Size(max = 50, message = "El primer apellido no puede exceder 50 caracteres")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El primer apellido solo puede contener letras y espacios")
    @Schema(description = "Primer apellido", example = "Gutierrez")
    private String priApellido;

    @NotBlank(message = "El segundo apellido es obligatorio")
    @Size(max = 50, message = "El segundo apellido no puede exceder 50 caracteres")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El segundo apellido solo puede contener letras y espacios")
    @Schema(description = "Segundo apellido", example = "Perez")
    private String segApellido;

    @NotNull(message = "El tipo de documento es obligatorio")
    @Schema(description = "Tipo de Documento", example = "CI")
    private TipoDocumento tipoDocumento;

    @NotBlank(message = "El documento es obligatorio")
    @Pattern(regexp = "^\\d{8}$", message = "El documento debe contener 8 dígitos sin guiones")
    @Schema(description = "Cédula de identidad (8 dígitos, sin guión)", example = "12345678")
    private String documento;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser anterior al día de hoy")
    @Schema(description = "Fecha de Nacimiento", example = "1990-01-01")
    private LocalDate fechaNacimiento;

    @NotNull(message = "El país es obligatorio")
    @Min(value = 1, message = "El país debe ser válido")
    @Schema(description = "País", example = "Uruguay")
    private int id_pais;

    @NotNull(message = "El departamento es obligatorio")
    @Min(value = 1, message = "El departamento debe ser válido")
    @Schema(description = "Departamento", example = "Río Negro")
    private int id_departamento;

    @NotNull(message = "La ciudad es obligatoria")
    @Min(value = 1, message = "La ciudad debe ser válida")
    @Schema(description = "Ciudad", example = "Fray Bentos")
    private int id_ciudad;

    @NotBlank(message = "La calle es obligatoria")
    @Size(max = 100, message = "La calle no puede exceder 100 caracteres")
    @Pattern(regexp = "^[\\p{L}0-9 .'-]+$", message = "La calle solo puede contener letras, números, espacios y caracteres .'-")
    @Schema(description = "Calle", example = "18 de julio")
    private String calle;

    @NotBlank(message = "El número de puerta es obligatorio")
    @Pattern(regexp = "^\\d{1,10}$", message = "Número de puerta inválido")
    @Schema(description = "Número de puerta", example = "12345")
    private String nroPuerta;

    @NotBlank(message = "El código postal es obligatorio")
    @Pattern(regexp = "^\\d{5}$", message = "El código postal debe tener 5 dígitos")
    @Schema(description = "Código postal", example = "12345")
    private String codPostal;

    @NotNull(message = "El tipo de usuario es obligatorio")
    @Schema(description = "Tipo de usuario", example = "SOCIO")
    private TipoUsuario tipoUsuario;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "Correo electrónico inválido")
    @Schema(description = "Correo electrónico", example = "ejemplo@correo.com")
    private String correo;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*\\W).+$",
            message = "La contraseña debe contener mayúsculas, minúsculas, números y caracteres especiales"
    )
    @ValidarPassword
    @Schema(description = "Contraseña", example = "Ejemplo1234$")
    private String password;
}
