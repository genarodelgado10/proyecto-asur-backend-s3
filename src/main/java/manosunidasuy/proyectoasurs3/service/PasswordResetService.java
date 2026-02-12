package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.passwordReset.PasswordResetRequest;
import manosunidasuy.proyectoasurs3.dto.passwordReset.PasswordResetRequestCorreo;
import manosunidasuy.proyectoasurs3.model.PasswordReset;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.PasswordResetRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.security.PasswordResetToken;
import manosunidasuy.proyectoasurs3.security.SecurityConfig;
import manosunidasuy.proyectoasurs3.utils.EnviarCorreo;
import manosunidasuy.proyectoasurs3.validaciones.ValidarFormatoPassword;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PasswordResetService {
    private PasswordResetToken passwordResetToken;
    private PasswordResetRepository passwordResetRepository;
    private UsuarioRepository usuarioRepository;
    private PasswordEncoder passwordEncoder;
    private EnviarCorreo enviarCorreo;

    public PasswordResetService(PasswordResetToken passwordResetToken, UsuarioRepository usuarioRepository, PasswordResetRepository passwordResetRepository, PasswordEncoder passwordEncoder, EnviarCorreo enviarCorreo){
        this.passwordResetToken = passwordResetToken;
        this.usuarioRepository = usuarioRepository;
        this.passwordResetRepository = passwordResetRepository;
        this.passwordEncoder = passwordEncoder;
        this.enviarCorreo = enviarCorreo;
    }

    public void crearResetPassword(PasswordResetRequestCorreo passwordResetRequestCorreo){
        Optional<Usuario> usuario = usuarioRepository.findByCorreo(passwordResetRequestCorreo.getCorreo());
        if(usuario.isEmpty()){
            throw new NullPointerException();
        }
        String token = passwordResetToken.generateToken(usuario.get());
        enviarCorreo.enviarCorreo(passwordResetRequestCorreo.getCorreo(), "Recuperacion de contraseña", "El token de recuperacion de contraseña es: " + token + "\n Tienes 15 minutos para utilizar este codigo");
    }

    public void modificarPassword(PasswordResetRequest passwordResetRequest){
        if(passwordResetToken.validateToken(passwordResetRequest.getToken())){
            PasswordReset passwordReset = passwordResetRepository.findByToken(passwordResetRequest.getToken());
            ValidarFormatoPassword.validarPassword(passwordResetRequest);
            String passwordHash = passwordEncoder.encode(passwordResetRequest.getPassword());
            passwordReset.getUsuario().setPassword(passwordHash);
            passwordReset.setUsado(true);
            enviarCorreo.enviarCorreo(passwordReset.getUsuario().getCorreo(), "Contraseña modificada", "Se ha modificado la contraseña recientemente\nSi no has sido tú te recomendamos que contactes con un administrativo.");
            usuarioRepository.save(passwordReset.getUsuario());
            passwordResetRepository.save(passwordReset);
        } else {
            throw new IllegalStateException(); // Cambiar excepcion
        }
    }
}
