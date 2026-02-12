package manosunidasuy.proyectoasurs3.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
@Entity
@Data
@AllArgsConstructor
@Table(name = "aud_usuarios")
@NoArgsConstructor
public class AudUsuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aud_usuario")
    private Integer id;
    private LocalDateTime fechaHora;
    private String operacion;
    private String terminal;
    @Column(name = "id_usuario")
    private Integer idUsuario;
    @Column(name = "tabla_afectada")
    private String tablaAfectada;

}
