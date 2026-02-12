package manosunidasuy.proyectoasurs3.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import manosunidasuy.proyectoasurs3.dto.usuario.UsuarioResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.LoginInvalidoException;
import manosunidasuy.proyectoasurs3.mapper.UsuarioMapper;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import javax.swing.text.html.Option;
import java.security.Key;
import java.util.*;
import java.util.function.Function;

@Component
public class JwtTokenUtil {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private UsuarioMapper usuarioMapper;
    @Autowired
    private CustomUsuarioDetailsService customUsuarioDetailsService;

    private final Key secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    @Getter
    private final Set<String> listaNegra = new HashSet<>();
    public String generateToken(String correo,UserDetails userDetails){
        //Extraigo los roles/permisos del usuario
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        String jwt = Jwts.builder()
                .setSubject(correo) //Pongo el correo como subject
                .claim("roles", roles) //Agrego los roles al token
                .setIssuedAt(new Date()) // Establezco la fecha de creacion
                .setExpiration(new Date(System.currentTimeMillis() + (5 * 60 * 60)*1000)) // Establezco 5 horas de expiracion
                .signWith(secretKey) //Firmo el token con una clave secreta
                .compact(); //Convierto en string JWT
        if(listaNegra.contains(jwt)){
            listaNegra.remove(jwt);
        }
        return jwt;
    }

    public UsuarioResponseDTO obtenerUsernamePorToken(HttpServletRequest req){
        if(req.getCookies() != null){
            for(Cookie cookie : req.getCookies()){
                if("jwt".equals(cookie.getName())){
                    if(validateToken(cookie.getValue(), customUsuarioDetailsService.loadUserByUsername(extractUsername(cookie.getValue())))){
                        Optional<Usuario> usuario = usuarioRepository.findByCorreo(extractUsername(cookie.getValue()));
                        return usuarioMapper.usuarioADTO(usuario.get());
                    }
                }
            }
        }
        return null;
    }
    public void logout(HttpServletRequest req){
        if(req.getCookies() != null){
            for(Cookie cookie : req.getCookies()){
                if("jwt".equals(cookie.getName())){
                    listaNegra.add(cookie.getValue());
                    cookie.setMaxAge(0);
                }
            }
        }
    }

    public boolean validarToken(HttpServletRequest req){
        if(req.getCookies() != null){
            for(Cookie cookie : req.getCookies()){
                if("jwt".equals(cookie.getName())){
                    if(validateToken(cookie.getValue(), customUsuarioDetailsService.loadUserByUsername(extractUsername(cookie.getValue()))) || !listaNegra.contains(cookie.getValue())){
                        return true;
                    }
                }
            }
        }
        throw new LoginInvalidoException();
    }






    public Boolean validateToken(String token, UserDetails userDetails){
        final String correo = extractUsername(token); // Extraigo el correo con el token
        return (correo.equals(userDetails.getUsername()) && !isTokenExpired(token)); // Verifico que el correo es el mismo y si el token no se vencio
    }
    public String extractUsername(String token){
        return extractClaim(token, Claims::getSubject); // Extraigo el correo con el token
    }
    public Date extractExpiration(String token){
        return extractClaim(token, Claims::getExpiration); // Extraigo la expiracion con el token
    }
    // Extraigo claim del token (subject, expiracion, roles, etc)
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    //Parseo el token, lo verifico, y devuelvo todos los datos contenidos
    private Claims extractAllClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    public Boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date()); // Devuelvo true si el token vencio
    }
}
