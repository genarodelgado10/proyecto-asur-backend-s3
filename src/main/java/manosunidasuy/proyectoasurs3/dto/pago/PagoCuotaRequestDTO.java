package manosunidasuy.proyectoasurs3.dto.pago;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PagoCuotaRequestDTO {

    @NotNull
    @Schema(description = "Fecha de cobro", example = "2025-06-20")
    private LocalDate fechaCobro;

    @Positive
    @Schema(description = "Monto del pago", example = "1500.50")
    private BigDecimal monto;

    @NotNull
    @Schema(description = "Forma de cobro", example = "EFECTIVO")
    private TipoCobro formaCobro;

    @NotNull
    @Schema(description = "ID del usuario que realiza el pago", example = "1")
    private Long idUsuario;

    @Schema(description = "Este valor siempre es true porque el pago es una cuota", example = "true", accessMode = Schema.AccessMode.READ_ONLY)
    private final Boolean cuota = true;
}

