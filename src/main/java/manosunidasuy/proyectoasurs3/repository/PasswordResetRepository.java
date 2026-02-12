package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.PasswordReset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PasswordResetRepository extends JpaRepository<PasswordReset, String> {
    PasswordReset findByToken(String token);
}
