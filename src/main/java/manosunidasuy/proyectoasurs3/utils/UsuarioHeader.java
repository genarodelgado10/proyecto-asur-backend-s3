package manosunidasuy.proyectoasurs3.utils;

import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UsuarioHeader {
    @Autowired
    public UsuarioRepository usuarioRepository;
    public Usuario obtenerUsuarioHeader() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Optional<Usuario> user = usuarioRepository.findByCorreo(auth.getName());
        return user.orElse(null);
    }
}
