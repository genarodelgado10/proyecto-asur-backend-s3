package manosunidasuy.proyectoasurs3.dto.pago;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PagoRequestDTO {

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
    @Schema(description = "Indica si el pago es una cuota (true) o por actividad/reserva (false)", example = "true")
    private Boolean cuota;

    @NotNull
    @Schema(description = "ID del usuario que realiza el pago", example = "1")
    private Long idUsuario;

    @Schema(description = "ID de la actividad asociada (solo si no es cuota ni reserva)", example = "2", nullable = true)
    private Long idActividad;

    @Schema(description = "ID de la reserva asociada (solo si no es cuota ni actividad)", example = "3", nullable = true)
    private Long idReserva;


}
