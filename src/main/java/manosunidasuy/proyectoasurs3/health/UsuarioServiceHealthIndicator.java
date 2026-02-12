package manosunidasuy.proyectoasurs3.health;

import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class UsuarioServiceHealthIndicator implements HealthIndicator {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public boolean verificarEstadoUsuario(){
        try{
            usuarioRepository.count();
            return true;
        } catch(Exception e){
            return false;
        }
    }

    @Override
    public Health health(){
        boolean servicioUsuarioFunciona = verificarEstadoUsuario();

        if(servicioUsuarioFunciona){
            return Health.up().withDetail("usuarioService", "Disponible").build();
        } else {
            return Health.down().withDetail("usuarioService", "No disponible").build();
        }
    }
}
