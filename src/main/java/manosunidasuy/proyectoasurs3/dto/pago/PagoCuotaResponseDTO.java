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
public class PagoCuotaResponseDTO {

    @Schema(description = "Fecha en que se realizó el cobro", example = "2025-06-20")
    private LocalDate fechaCobro;

    @Schema(description = "Monto cobrado", example = "1500.50")
    private BigDecimal monto;

    @Schema(description = "Forma de cobro", example = "EFECTIVO")
    private TipoCobro formaCobro;

    @Schema(description = "Siempre true porque es un pago de cuota", example = "true", defaultValue = "true")
    private final Boolean cuota = true;

    @Schema(description = "ID del usuario que pagó", example = "1")
    private Long idUsuario;
}

