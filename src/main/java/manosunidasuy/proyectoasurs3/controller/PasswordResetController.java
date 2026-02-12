package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import manosunidasuy.proyectoasurs3.dto.passwordReset.PasswordResetRequest;
import manosunidasuy.proyectoasurs3.dto.passwordReset.PasswordResetRequestCorreo;
import manosunidasuy.proyectoasurs3.service.PasswordResetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "02.Recuperacion de contraseña", description = "Recuperar el acceso de usuarios al sistema")
@RequestMapping("/password-reset")
public class PasswordResetController {
    @Autowired
    private PasswordResetService passwordResetService;

    @Operation(
            summary = "Crear token de recuperacion",
            description = "Crea un codigo el cual permite reiniciar la contraseña en caso de olvidarla"
    )
    @PostMapping("/crear-token")
    public ResponseEntity<String> crearToken(@RequestBody PasswordResetRequestCorreo correo){
        passwordResetService.crearResetPassword(correo);
        return ResponseEntity.ok("Token enviado a su correo");
    }
    @Operation(
            summary = "Restablecer Contraseña",
            description = "Restablece la contraseña a travez de un codigo generado"
    )

    @PatchMapping("/modificar")
    public ResponseEntity<String> modificarPassword(@RequestBody @Valid PasswordResetRequest passwordResetRequest){
        passwordResetService.modificarPassword(passwordResetRequest);
        return ResponseEntity.ok("Contraseña actualizada con exito");
    }
}
