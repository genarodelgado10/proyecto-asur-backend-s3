package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;

import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
@Table(name= "pago")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago", nullable = false)
    private Long id;

    @Column(name="fecha_cobro", nullable = false)
    private LocalDate fechaCobro;

    @Column(name="monto", nullable = false)
    private BigDecimal monto;

    @Column(name="forma_cobro", nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoCobro formaCobro;

    @Column(name = "cuota", nullable = false)
    private Boolean cuota;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_actividad", referencedColumnName = "id_actividad")
    private Actividad actividad;


    @ManyToOne
    @JoinColumn(name = "id_reserva", referencedColumnName = "id_reserva")
    private ReservaEspacio reserva;

}
