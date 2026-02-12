package manosunidasuy.proyectoasurs3.dto.reservaespacio.admin;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
public class ReservaEspacioResponseAdmin {
    private Long id;
    private LocalDate fechaReserva;
    private LocalTime horaReserva;
    private int duracion;
    private int cantidadPersonas;
    private LocalDate vencimientoSena;
    private LocalDate fechPagoSena;
    private BigDecimal impPagado;
    private BigDecimal impAPagar;
    private BigDecimal saldoPend;
    private LocalDate confReserva;
    private LocalTime horaConfReserva;
    private Boolean resCancelada;
    private Long idUsuario;
    private int idEspacio;
}
