package manosunidasuy.proyectoasurs3.dto.pago.admin;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class PagoActResResponseAdmin {
    private Long id;
    private LocalDate fechaCobro;
    private BigDecimal monto;
    private TipoCobro tipoCobro;
    private Boolean cuota;
    private Long idUsuario;
    @Schema(nullable = true)
    private Long idActividad;
    @Schema(nullable = true)
    private Long idReserva;
}
