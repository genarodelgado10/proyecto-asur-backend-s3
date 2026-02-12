package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.model.AuxAdmin;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.AuxAdministrativoRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuxAdministrativoService {
    @Autowired
    private AuxAdministrativoRepository auxAdministrativoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    public void crearAdmin(String correo){
        Optional<Usuario> usuario = usuarioRepository.findByCorreo(correo);
        AuxAdmin admin = new AuxAdmin();
        admin.setIdUsuario((int) usuario.get().getId());
        auxAdministrativoRepository.save(admin);
    }
}
