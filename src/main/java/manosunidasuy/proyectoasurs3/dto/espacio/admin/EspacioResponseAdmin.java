package manosunidasuy.proyectoasurs3.dto.espacio.admin;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class EspacioResponseAdmin {
    private int id;
    private String nombre;
    private int capacidad;
    private BigDecimal precioSocio;
    private BigDecimal precioNoSocio;
    private LocalDate vigPrecio;
    private String observacion;
    private Boolean estado;
}
