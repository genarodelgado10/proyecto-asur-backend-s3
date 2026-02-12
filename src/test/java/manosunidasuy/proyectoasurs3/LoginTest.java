package manosunidasuy.proyectoasurs3;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import manosunidasuy.proyectoasurs3.controller.AuthController;
import manosunidasuy.proyectoasurs3.dto.auth.AuthRequest;
import manosunidasuy.proyectoasurs3.security.jwt.CustomUsuarioDetailsService;
import manosunidasuy.proyectoasurs3.security.jwt.JwtTokenUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

public class LoginTest {

    private AuthenticationManager authenticationManager;
    private JwtTokenUtil jwtTokenUtil;
    private CustomUsuarioDetailsService userDetailsService;
    private AuthController authController;

    @BeforeEach
    void setUp() {
        authenticationManager = mock(AuthenticationManager.class);
        jwtTokenUtil = mock(JwtTokenUtil.class);
        userDetailsService = mock(CustomUsuarioDetailsService.class);

        authController = new AuthController(authenticationManager, userDetailsService, jwtTokenUtil);
    }

    @Test
    void testLogin() throws Exception {

        AuthRequest request = new AuthRequest();

        request.setUsername("test@example.com");
        request.setPassword("password123");


        UserDetails userDetails = User.withUsername("test@example.com")
                .password("password123")
                .roles("USER")
                .build();

        when(userDetailsService.loadUserByUsername("test@example.com"))
                .thenReturn(userDetails);


        when(jwtTokenUtil.generateToken("test@example.com", userDetails))
                .thenReturn("mocked-jwt");


        HttpServletResponse response = mock(HttpServletResponse.class);


        ResponseEntity<?> res =
                authController.createAuthenticationToken(request, response);


        @SuppressWarnings("unchecked")
        Map<String, Object> body = (Map<String, Object>) res.getBody();

        assertNotNull(body);
        assertEquals("Login exitoso", body.get("message"));


        verify(authenticationManager).authenticate(
                new UsernamePasswordAuthenticationToken("test@example.com", "password123")
        );


        verify(jwtTokenUtil).generateToken("test@example.com", userDetails);


        verify(response).addCookie(argThat((Cookie cookie) ->
                "jwt".equals(cookie.getName()) &&
                        "mocked-jwt".equals(cookie.getValue()) &&
                        cookie.isHttpOnly()
        ));
    }
}
