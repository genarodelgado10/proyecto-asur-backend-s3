package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "reserva_espacios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservaEspacio {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id_reserva", nullable = false)
private Long id;

@Column(name = "fec_reserva_actividad")
private LocalDate fecha_reserva;

@Column(name = "hora_reserva_actividad")
private LocalTime hora_reserva;

@Column(name = "duracion")
private int duracion;

@Column(name = "cantidad_personas")
private int cantidad_personas;

@Column(name = "fec_vto_sena", insertable = false, updatable = false) //no se insertan datos porque se genera automaticamente.
private LocalDate vencimiento_sena;

@Column(name = "fec_pago_senia")
private LocalDate fec_pago_senia;

@Column(name = "imp_pagado")
private BigDecimal imp_pagado;

@Column(name = "imp_a_pagar")
private BigDecimal imp_a_pagar;

@Column(name ="sdo_pendiente", insertable = false, updatable = false) //calculo generado automaticamente.
private BigDecimal saldo_pend;

@Column(name = "fec_conf_reserva")
private LocalDate conf_reserva;

@Column(name = "hora_conf_reserva")
private LocalTime hora_conf_reserva;

@Column(name = "res_cancelada")
private Boolean resCancelada;

@ManyToOne
@JoinColumn(name = "id_usuario", nullable = false)
private Usuario usuario;

@ManyToOne
@JoinColumn(name = "id_espacio", nullable = false)
private Espacio espacio;


}
