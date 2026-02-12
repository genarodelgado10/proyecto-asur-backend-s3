package manosunidasuy.proyectoasurs3.security;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.security.jwt.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

@Component
public class CustomOAuth2SuccessHandler implements AuthenticationSuccessHandler {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private JwtTokenUtil jwtTokenUtil;


    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException{
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");

        Optional<Usuario> usuarioOpt = usuarioRepository.findByCorreo(email);

        if(usuarioOpt.isEmpty()){
            response.sendRedirect("http://localhost:5173/register?email=" + email);
        } else {
            if(usuarioOpt.get().isEstado()){
                final UserDetails userDetails = userDetailsService.loadUserByUsername(email);
                final String jwt = jwtTokenUtil.generateToken(email, userDetails);

                Cookie cookie = new Cookie("jwt", jwt);
                cookie.setHttpOnly(true);
                cookie.setSecure(false);         // CAMBIAR
                cookie.setPath("/");
                cookie.setMaxAge(5 * 60 * 60);


                response.addCookie(cookie);
                response.sendRedirect("http://localhost:5173/home");
            } else {
                throw new NullPointerException();
            }
        }
    }
}
