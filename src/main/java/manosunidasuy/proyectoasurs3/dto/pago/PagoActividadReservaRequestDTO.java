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
public class PagoActividadReservaRequestDTO {

    @NotNull
    @Schema(description = "Fecha del cobro", example = "2025-06-20")
    private LocalDate fechaCobro;

    @Positive
    @Schema(description = "Monto a cobrar", example = "1800.00")
    private BigDecimal monto;

    @NotNull
    @Schema(description = "Forma de cobro", example = "CREDITO")
    private TipoCobro formaCobro;

    @NotNull
    @Schema(description = "ID del usuario que realiza el pago", example = "1")
    private Long idUsuario;

    @Schema(
            description = "ID de la actividad asociada si el pago es por actividad. No debe usarse junto con idReserva.",
            example = "2",
            nullable = true
    )
    private Long idActividad;

    @Schema(
            description = "ID de la reserva asociada si el pago es por reserva. No debe usarse junto con idActividad.",
            example = "3",
            nullable = true
    )
    private Long idReserva;
}
