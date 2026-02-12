package manosunidasuy.proyectoasurs3.dto.espacio;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EspacioRequestDTO {
    @NotBlank(message = "El nombre del espacio es obligatorio")
    @Size(max = 20, message = "El nombre del espacio no puede exceder 20 caracteres")
    @Schema(description = "Nombre del Espacio", example = "Espacio Recreativo")
    private String nombre;


    @NotNull
    @Min(value = 1, message = "La capacidad debe ser al menos 1")
    @Schema(description = "Capacidad del Espacio", example = "100")
    private int capacidad;

    @NotNull(message = "El precio para socio es obligatorio")
    @DecimalMin(value = "0.0", message = "El precio para socio debe ser mayor que cero")
    @Schema(description = "Precio para Socio", example = "500")
    private BigDecimal precio_socio;

    @NotNull
    @DecimalMin(value = "0.0", message = "El precio para no socio debe ser mayor que cero")
    @Schema(description = "Precio para No Socio", example = "750")
    private BigDecimal precio_no_socio;

    @NotNull
    @FutureOrPresent(message = "La vigencia debe ser hoy o una fecha futura")
    @Schema(description = "Vigencia del Precio", example = "2025-09-12")
    private LocalDate vigprecio;

    @Size(max = 100, message = "La observación no puede exceder 100 caracteres")
    @Schema(description = "Observacion", example = "Observacion del Espacio")
    private String observacion;
}
