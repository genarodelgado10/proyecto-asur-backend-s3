package manosunidasuy.proyectoasurs3.dto.socio;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class SocioRequestDTO {

    @NotBlank(message = "La categoría es obligatoria")
    @Size(max = 30, message = "La categoría no puede superar los 30 caracteres")
    @Pattern(regexp = "^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$", message = "La categoría solo puede contener letras y espacios")
    @Schema(description = "Categoría del socio", example = "Juvenil")
    private String categoria;

    @NotNull(message = "Debe indicarse si tiene dificultad auditiva")
    @Schema(description = "¿Tiene dificultad auditiva?", example = "true")
    private Boolean dificultadAuditiva;

    @NotNull(message = "Debe indicarse si conoce lengua de señas")
    @Schema(description = "¿Conoce lengua de señas?", example = "true")
    private Boolean lenguaSenas;

    @Positive(message = "El ID de subcomisión debe ser positivo")
    @Schema(description = "ID de la subcomisión a la que pertenece", example = "1", nullable = true)
    private Integer idSubcomision;
}

