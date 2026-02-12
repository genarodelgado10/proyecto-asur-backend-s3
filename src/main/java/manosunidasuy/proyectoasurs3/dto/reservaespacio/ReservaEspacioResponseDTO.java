package manosunidasuy.proyectoasurs3.dto.reservaespacio;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ReservaEspacioResponseDTO {

    @Schema(description = "ID de la reserva")
    private Long id;
    @Schema(description = "Nombre del espacio reservado")
    private String nombreEspacio;
    @Schema(name = "Fecha de la Reserva")
    private LocalDate fecha_reserva;
    @Schema(name = "Hora de la Reserva")
    private LocalTime hora_reserva;
    @Schema(name = "Duracion en Horas")
    private int duracion;
    @Schema(name = "Cantidad Personas")
    private int cantidad_personas;
    @Schema(name = "Vencimiento Seña")
    private LocalDate vencimiento_sena;
    @Schema(name = "Fecha Pago Senia")
    private LocalDate fec_pago_senia;
    @Schema(name = "Importe Pagado")
    private BigDecimal imp_pagado;
    @Schema(name = "Importe a Pagar")
    private BigDecimal imp_a_pagar;
    @Schema(name = "Saldo Pendiente")
    private BigDecimal saldo_pend;
    @Schema(name = "Confirmacion Reserva")
    private LocalDate conf_reserva;
    @Schema(name = "Hora Confirmacion Reserva")
    private LocalTime hora_conf_reserva;
    @Schema(name = "Reserva Cancelada")
    private Boolean resCancelada;

}
