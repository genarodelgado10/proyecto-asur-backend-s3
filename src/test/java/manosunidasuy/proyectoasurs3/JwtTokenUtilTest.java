package manosunidasuy.proyectoasurs3;

import io.jsonwebtoken.Claims;
import manosunidasuy.proyectoasurs3.security.jwt.JwtTokenUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class JwtTokenUtilTest {

    private JwtTokenUtil jwtTokenUtil;

    @BeforeEach
    void setUp(){
        jwtTokenUtil = new JwtTokenUtil();
    }

    @Test
    void testGenerateToken(){
        UserDetails userDetails = User.withUsername("correo@test.com")
                .password("1234")
                .roles("USER")
                .build();

        String token = jwtTokenUtil.generateToken(userDetails.getUsername(), userDetails);

        assertNotNull(token); //generateToken testeado
        assertFalse(jwtTokenUtil.isTokenExpired(token));
        assertEquals("correo@test.com", jwtTokenUtil.extractUsername(token)); //extractUsername testeado
        assertTrue(jwtTokenUtil.validateToken(token, userDetails));
    }
    @Test
    void testExtractExpiration(){
        UserDetails userDetails = User.withUsername("correo@test.com")
                .password("1234")
                .roles("USER")
                .build();

        String token = jwtTokenUtil.generateToken(userDetails.getUsername(), userDetails);
        Date expiration = jwtTokenUtil.extractExpiration(token);

        assertNotNull(expiration);
        assertTrue(expiration.after(new Date()));
    }
    @Test
    void testIsTokenExpired(){
        UserDetails userDetails = User.withUsername("correo@test.com")
                .password("1234")
                .roles("USER")
                .build();
        String token = jwtTokenUtil.generateToken(userDetails.getUsername(), userDetails);
        assertFalse(jwtTokenUtil.isTokenExpired(token));
    }

    @Test
    void testExtractClaim(){
        UserDetails userDetails = User.withUsername("correo@test.com")
                .password("1234")
                .roles("USER")
                .build();
        String token = jwtTokenUtil.generateToken(userDetails.getUsername(), userDetails);
        String subject = jwtTokenUtil.extractClaim(token, Claims::getSubject);
        assertEquals("correo@test.com", subject);
    }
}
