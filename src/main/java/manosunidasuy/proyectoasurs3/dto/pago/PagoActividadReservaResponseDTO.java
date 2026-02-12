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
public class PagoActividadReservaResponseDTO {

    @Schema(description = "Fecha en que se realizó el cobro", example = "2025-06-20")
    private LocalDate fechaCobro;

    @Schema(description = "Monto cobrado", example = "1800.00")
    private BigDecimal monto;

    @Schema(description = "Forma de cobro", example = "CREDITO")
    private TipoCobro formaCobro;

    @Schema(description = "ID del usuario que pagó", example = "1")
    private Long idUsuario;

    @Schema(description = "ID de la actividad si el pago fue por actividad. Null si es por reserva.", example = "2", nullable = true)
    private Long idActividad;

    @Schema(description = "ID de la reserva si el pago fue por reserva. Null si es por actividad.", example = "3", nullable = true)
    private Long idReserva;
}

