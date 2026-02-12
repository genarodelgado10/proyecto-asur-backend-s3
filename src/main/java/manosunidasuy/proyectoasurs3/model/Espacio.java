package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name= "espacios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Espacio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_espacio", nullable = false)
    private int id;

    @Column(name="nom_espacio", nullable = false)
    private String nombre;

    @Column(name="capacidad", nullable = false)
    private int capacidad;

    @Column(name="precio_socio")
    private BigDecimal precio_socio;

    @Column(name="precio_no_socio")
    private BigDecimal precio_no_socio;

    @Column(name="vig_precio")
    private LocalDate vigprecio;

    @Column(name="esp_observacion")
    private String observacion;

    @Column(name="esp_estado", nullable = false)
    private Boolean estado;
}
