package manosunidasuy.proyectoasurs3.security.jwt;

import jakarta.annotation.PostConstruct;
import manosunidasuy.proyectoasurs3.enums.TipoDocumento;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;

@Service
public class CustomUsuarioDetailsService implements UserDetailsService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    //Carga un usuario cuando alguien intenta iniciar sesion
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        //Busco al usuario por el correo (unique key)
        Usuario usuario = usuarioRepository.findByCorreo(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        if(!usuario.isEstado()){
            throw new NullPointerException();
        }
        //Creo el objeto userDetails con sus respectivos parametros
        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getCorreo())
                .password(usuario.getPassword())
                .roles(usuario.getTipoUsuario().toString())
                .build();
    }

    @PostConstruct
    public void initUsers(){
        //Valido que no haya ningun usuario en la bd y agrego un admin
        if(usuarioRepository.findAll().isEmpty()){
            Usuario admin = new Usuario();
            admin.setCorreo("admin@admin.com");
            admin.setPassword(passwordEncoder().encode("admin123"));
            admin.setTipoUsuario(TipoUsuario.ADMIN);
            admin.setPriNombre("Admin");
            admin.setSegNombre("Admin");
            admin.setPriApellido("Admin");
            admin.setSegApellido("Admin");
            admin.setTipoDocumento(TipoDocumento.CI);
            admin.setDocumento("12345678");
            admin.setFechaNacimiento(LocalDate.of(1999, 1, 1));
            admin.setId_pais(229);
            admin.setId_departamento(12);
            admin.setId_ciudad(28);
            admin.setCalle("18 de julio");
            admin.setNroPuerta("1234");
            admin.setCodPostal("12345");
            admin.setEstado(true);

            usuarioRepository.save(admin);
        }
    }
}
