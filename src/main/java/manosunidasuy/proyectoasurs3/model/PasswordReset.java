package manosunidasuy.proyectoasurs3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Builder
@Table(name = "password_reset_token")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PasswordReset {
    @Id
    private String token;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Usuario usuario;

    @Column(name = "expiration")
    private LocalDateTime expiracion;

    @Column(name = "used")
    private boolean usado;
}
