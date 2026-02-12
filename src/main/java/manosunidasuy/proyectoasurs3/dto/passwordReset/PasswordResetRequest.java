package manosunidasuy.proyectoasurs3.dto.passwordReset;

import lombok.Data;
import manosunidasuy.proyectoasurs3.validaciones.ValidarPassword;

@Data
public class PasswordResetRequest {
    private String token;
    @ValidarPassword
    private String password;
}
