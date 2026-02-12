package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import manosunidasuy.proyectoasurs3.dto.auth.AuthRequest;
import manosunidasuy.proyectoasurs3.dto.auth.AuthResponse;
import manosunidasuy.proyectoasurs3.dto.usuario.UsuarioResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.LoginInvalidoException;
import manosunidasuy.proyectoasurs3.exceptions.UsuarioNoEncontradoException;
import manosunidasuy.proyectoasurs3.security.jwt.CustomUsuarioDetailsService;
import manosunidasuy.proyectoasurs3.security.jwt.JwtTokenUtil;

import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@Tag(name = "01.Autenticador", description = "Autenticar usuarios en el sistema")
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final CustomUsuarioDetailsService userDetailsService;
    private final JwtTokenUtil jwtTokenUtil;

    public AuthController(AuthenticationManager authenticationManager, CustomUsuarioDetailsService userDetailsService, JwtTokenUtil jwtTokenUtil){
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtTokenUtil = jwtTokenUtil;
    }
    @ApiResponses({
            @ApiResponse(responseCode = "403", description = "Usuario o contraseña incorrecto"),
            @ApiResponse(responseCode = "200", description = "Sesion iniciada con exito")
    })
    @Operation(
            summary = "Iniciar Sesion",
            description = "Inicia sesion en el sistema generando un token"
    )

    @PostMapping("/login")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthRequest authRequest, HttpServletResponse response) throws Exception {

        authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
        final UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getUsername());
        final String jwt = jwtTokenUtil.generateToken(authRequest.getUsername(), userDetails);

        Cookie cookie = new Cookie("jwt", jwt);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);         // CAMBIAR
        cookie.setPath("/");
        cookie.setMaxAge(5 * 60 * 60);


        response.addCookie(cookie);

        return ResponseEntity.ok(Map.of("message", "Login exitoso"));
    }

    @GetMapping("/getUser")
    public ResponseEntity<?> obtenerUsuarioPorToken(HttpServletRequest req){
        UsuarioResponseDTO usuario = jwtTokenUtil.obtenerUsernamePorToken(req);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Token inválido o expirado");
        }
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/validate")
    public ResponseEntity<Boolean> validarToken(HttpServletRequest req){
        return ResponseEntity.ok(jwtTokenUtil.validarToken(req));
    }
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest req, HttpServletResponse response){
        Cookie deleteCookie = new Cookie("jwt", null);
        deleteCookie.setHttpOnly(true);
        deleteCookie.setSecure(true);
        deleteCookie.setPath("/");
        deleteCookie.setMaxAge(0);
        response.addCookie(deleteCookie);
        jwtTokenUtil.logout(req);
        return ResponseEntity.ok("Sesion cerrada");
    }

    @ExceptionHandler(value = BadCredentialsException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleUsuarioNoEncontradoException(BadCredentialsException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = LoginInvalidoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleLoginInvalidoException(LoginInvalidoException ex){
        return new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), ex.getMessage());
    }
}
