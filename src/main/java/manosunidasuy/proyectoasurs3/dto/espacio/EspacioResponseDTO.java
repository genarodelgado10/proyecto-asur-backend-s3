package manosunidasuy.proyectoasurs3.dto.espacio;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EspacioResponseDTO {

    @Schema(description = "ID del Espacio")
    private Integer id;

    @Schema(name = "Nombre del Espacio")
     private String nombre;

    @Schema(name = "Capacidad del Espacio")
    private int capacidad;

    @Schema(name = "Precio para Socio")
    private BigDecimal precio_socio;

    @Schema(name = "Precio para No Socio")
    private BigDecimal precio_no_socio;

    @Schema(name = "Vigencia del Precio")
    private LocalDate vigprecio;

    @Schema(name = "Observacion")
    private String observacion;

    @Schema(name = "Estado")
    private Boolean estado;
}
