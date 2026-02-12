package manosunidasuy.proyectoasurs3.dto.pago;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PagoResponseDTO {

    @Schema(description = "Fecha en que se realizó el cobro", example = "2025-06-20")
    private LocalDate fechaCobro;

    @Schema(description = "Monto cobrado", example = "1500.50")
    private BigDecimal monto;

    @Schema(description = "Forma de cobro", example = "TRANSFER")
    private TipoCobro formaCobro;

    @Schema(description = "Indica si el pago corresponde a una cuota", example = "true")
    private Boolean cuota;

    @Schema(description = "ID del usuario que pagó", example = "1")
    private Long idUsuario;

    @Schema(
            description = "ID de la actividad asociada si el pago fue por actividad. Será null si es por cuota o reserva.",
            example = "2", nullable = true
    )
    private Long idActividad;

    @Schema(
            description = "ID de la reserva asociada si el pago fue por reserva. Será null si es por cuota o actividad.",
            example = "3", nullable = true
    )
    private Long idReserva;

}