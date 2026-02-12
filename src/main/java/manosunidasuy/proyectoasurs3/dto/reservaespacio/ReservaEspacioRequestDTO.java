package manosunidasuy.proyectoasurs3.dto.reservaespacio;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ReservaEspacioRequestDTO {

    //Inicializo commit para mi Laptop

    @NotNull
    @Schema(description = "ID del espacio a reservar", example = "1")
    private Integer id_espacio;

    @NotNull
    @Schema(description = "Fecha de la Reserva", example = "2025-10-10")
    private LocalDate fecha_reserva;

    @NotNull
    @Schema(description = "Hora de la Reserva", example = "14:30")
    private LocalTime hora_reserva;

    @NotNull
    @Schema(description = "Duracion en Horas", example = "3")
    private int duracion;

    @NotNull
    @Schema(description = "Cantidad de Personas", example = "50")
    private int cantidad_personas;


    @NotNull
    @Schema(description = "Importe Pagado", example = "200")
    private BigDecimal imp_pagado;

}
