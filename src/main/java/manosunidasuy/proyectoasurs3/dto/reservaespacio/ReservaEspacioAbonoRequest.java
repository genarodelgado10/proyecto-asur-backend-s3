package manosunidasuy.proyectoasurs3.dto.reservaespacio;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ReservaEspacioAbonoRequest {

    @NotNull
    @Schema(description="Monto a abonar", example="100")
    private BigDecimal imp_pagado;

}
