package manosunidasuy.proyectoasurs3.security;

import manosunidasuy.proyectoasurs3.model.PasswordReset;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.PasswordResetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class PasswordResetToken {
    @Autowired
    private PasswordResetRepository passwordResetRepository;

    public String generateToken(Usuario usuario){
        PasswordReset passwordReset = PasswordReset.builder()
                .token(UUID.randomUUID().toString())
                .expiracion(LocalDateTime.now().plusMinutes(15))
                .usuario(usuario)
                .usado(false)
                .build();
        passwordResetRepository.save(passwordReset);
        return passwordReset.getToken();
    }
    public Boolean validateToken(String token){
        PasswordReset passwordReset = passwordResetRepository.findByToken(token);
        if(passwordReset == null){
            return false;
        }
        if(passwordReset.isUsado()){
            return false;
        }
        if(passwordReset.getExpiracion().isBefore(LocalDateTime.now())){
            return false;
        }
        if(!passwordReset.getUsuario().isEstado()){
            return false;
        }
        return true;
    }
}
