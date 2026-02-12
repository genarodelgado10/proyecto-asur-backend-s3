package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.passwordReset.PasswordResetRequest;
import manosunidasuy.proyectoasurs3.dto.passwordReset.PasswordResetRequestCorreo;
import manosunidasuy.proyectoasurs3.model.PasswordReset;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.PasswordResetRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.security.PasswordResetToken;
import manosunidasuy.proyectoasurs3.service.PasswordResetService;
import manosunidasuy.proyectoasurs3.utils.EnviarCorreo;
import manosunidasuy.proyectoasurs3.validaciones.ValidarFormatoPassword;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PasswordResetServiceTest {

    @Mock
    private PasswordResetToken passwordResetToken;
    @Mock
    private UsuarioRepository usuarioRepository;
    @Mock
    private PasswordResetRepository passwordResetRepository;
    @Mock
    private EnviarCorreo enviarCorreo;
    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private PasswordResetService passwordResetService;

    private Usuario usuario;
    private PasswordReset passwordReset;

    @BeforeEach
    void setup() {
        usuario = new Usuario();
        usuario.setCorreo("test@correo.com");
        usuario.setEstado(true);

        passwordReset = PasswordReset.builder()
                .token("1234")
                .usuario(usuario)
                .usado(false)
                .expiracion(LocalDateTime.now().plusMinutes(10))
                .build();
    }

    @Test
    void crearResetPasswordCorreoExiste() {
        PasswordResetRequestCorreo dto = new PasswordResetRequestCorreo();
        dto.setCorreo("test@correo.com");

        when(usuarioRepository.findByCorreo("test@correo.com"))
                .thenReturn(Optional.of(usuario));
        when(passwordResetToken.generateToken(usuario))
                .thenReturn("1234");

        passwordResetService.crearResetPassword(dto);

        verify(enviarCorreo).enviarCorreo(
                eq("test@correo.com"),
                eq("Recuperacion de contraseña"),
                contains("1234")
        );
    }

    @Test
    void crearResetPasswordCorreoNoExiste() {
        PasswordResetRequestCorreo dto = new PasswordResetRequestCorreo();
        dto.setCorreo("invalido@correo.com");

        when(usuarioRepository.findByCorreo("invalido@correo.com"))
                .thenReturn(Optional.empty());

        assertThrows(NullPointerException.class,
                () -> passwordResetService.crearResetPassword(dto));
    }

    @Test
    void modificarPasswordTokenValidoContrasenaValida() {
        PasswordResetRequest dto = new PasswordResetRequest();
        dto.setToken("1234");
        dto.setPassword("Val1da!");

        when(passwordResetToken.validateToken("1234")).thenReturn(true);
        when(passwordResetRepository.findByToken("1234")).thenReturn(passwordReset);
        when(passwordEncoder.encode("Val1da!")).thenReturn("hashed");

        passwordResetService.modificarPassword(dto);

        assertTrue(passwordReset.isUsado());
        assertEquals("hashed", usuario.getPassword());

        verify(usuarioRepository).save(usuario);
        verify(passwordResetRepository).save(passwordReset);
        verify(enviarCorreo).enviarCorreo(
                eq("test@correo.com"),
                eq("Contraseña modificada"),
                contains("Se ha modificado")
        );
    }

    @Test
    void modificarPasswordTokenInvalido() {
        PasswordResetRequest dto = new PasswordResetRequest();
        dto.setToken("invalido");
        dto.setPassword("Val1da!");

        when(passwordResetToken.validateToken("invalido"))
                .thenReturn(false);

        assertThrows(IllegalStateException.class,
                () -> passwordResetService.modificarPassword(dto));
    }

    @Test
    void modificarPasswordContrasenaInvalida() {
        PasswordResetRequest dto = new PasswordResetRequest();
        dto.setToken("1234");
        dto.setPassword("simple");

        assertFalse(ValidarFormatoPassword.validarPassword(dto));


        when(passwordResetToken.validateToken("1234")).thenReturn(true);
        when(passwordResetRepository.findByToken("1234")).thenReturn(passwordReset);


        assertDoesNotThrow(() -> passwordResetService.modificarPassword(dto));
    }
}
