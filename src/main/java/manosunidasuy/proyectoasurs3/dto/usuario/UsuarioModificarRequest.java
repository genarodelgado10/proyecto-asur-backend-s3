package manosunidasuy.proyectoasurs3.dto.usuario;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.validaciones.ValidarPassword;

import java.time.LocalDate;

@Data
public class UsuarioModificarRequest {

    @NotBlank(message = "El primer nombre es obligatorio")
    @Size(max = 50)
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$")
    @Schema(description = "Primer nombre", example = "Genaro")
    private String priNombre;

    @Size(max = 50)
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$")
    @Schema(description = "Segundo Nombre", example = "Juan")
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

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser anterior al día de hoy")
    @Schema(description = "Fecha de Nacimiento", example = "1990-01-01")
    private LocalDate fechaNacimiento;

    @Min(value = 1, message = "El país debe ser un identificador válido")
    @Max(value = 399, message = "El país no puede exceder 399")
    @Schema(description = "ID País", example = "1")
    private int id_pais;

    @Min(value = 1, message = "El departamento debe ser un identificador válido")
    @Schema(description = "ID Departamento", example = "1")
    private int id_departamento;

    @Min(value = 1, message = "La ciudad debe ser un identificador válido")
    @Schema(description = "ID Ciudad", example = "1")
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


    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*\\W).+$",
            message = "La contraseña debe contener mayúsculas, minúsculas, números y caracteres especiales"
    )
    @ValidarPassword
    @Schema(description = "Contraseña (solo si querés cambiarla)", example = "Ejemplo1234$")
    private String password;

    @Schema(description = "Contraseña actual (solo si querés cambiarla)", example = "Vieja123$")
    private String passwordActual;
}
