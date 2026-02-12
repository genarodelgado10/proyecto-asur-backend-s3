package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.perfil.PerfilAsignacionResponse;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilEstadoResponse;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilRequestDTO;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilResponseDTO;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.exceptions.IdPerfilNoExistenteException;
import manosunidasuy.proyectoasurs3.exceptions.IdUsuarioNoExistenteException;
import manosunidasuy.proyectoasurs3.mapper.PerfilMapper;
import manosunidasuy.proyectoasurs3.model.Perfil;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.PerfilRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import manosunidasuy.proyectoasurs3.validaciones.ValidarCampos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PerfilService {
    @Autowired
    private PerfilRepository perfilRepository;

    @Autowired
    private PerfilMapper perfilMapper;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private UsuarioHeader usuarioHeader;

    public PerfilResponseDTO crearPerfil(PerfilRequestDTO dto) {
        ValidarCampos.validarCampos(dto);
        Perfil perfil = perfilMapper.requestAPerfil(dto);
        if (perfil.getEstado() == null){
            perfil.setEstado(false);
        }
        perfil = perfilRepository.save(perfil);
        return perfilMapper.perfilADTO(perfil);

    }
    public List<?> getAllPerfilesByEstado(Boolean estado, Pageable pageable) {
        Usuario user = usuarioHeader.obtenerUsuarioHeader();
        Page<Perfil> perfilPage;
        if (estado == null){
            perfilPage = perfilRepository.findAll(pageable);
        } else {
            perfilPage = perfilRepository.findByEstado(estado, pageable);
        }
        if(user.getTipoUsuario() == TipoUsuario.ADMIN){
            return perfilPage.stream().map(perfil -> perfilMapper.perfilAAdminDTO(perfil)).collect(Collectors.toList());
        } else {
            return perfilPage.stream().map(perfil -> perfilMapper.perfilADTO(perfil)).collect(Collectors.toList());
        }
    }

    @Transactional
    public PerfilResponseDTO obtenerPerfilPorId(int id) {
        return perfilRepository.findById(id)
                .map(perfilMapper::perfilADTO)   // ya usás este mapper en otros métodos
                .orElseThrow(IdPerfilNoExistenteException::new);
    }
    public PerfilResponseDTO modificarPerfil(int id, PerfilRequestDTO dto) {
        ValidarCampos.validarCampos(dto);
        return perfilRepository.findById(id)
                .map(perfil -> {
                    perfil.setNombre(dto.getNom_perfil());
                    perfil.setDescripcion(dto.getDes_perfil());
                    perfilRepository.save(perfil);
                    return perfilMapper.perfilADTO(perfil);
                })
                .orElseThrow(IdPerfilNoExistenteException::new);

    }
    public void eliminarPerfil(int id) {
        Optional<Perfil> perfilExistente = perfilRepository.findById(id);

        if (perfilExistente.isEmpty()) {
            throw new IdPerfilNoExistenteException();
        }

        Perfil perfil = perfilExistente.get();
        if (!perfil.getEstado()) {
            throw new IllegalStateException("El perfil con id " + id + " ya se encuentra inactivo.");
        }

        perfil.setEstado(false);
        perfilRepository.save(perfil);
    }
    public PerfilEstadoResponse actualizarEstado(int id){
        Optional<Perfil> perfil = perfilRepository.findById(id);
        if(perfil.isEmpty()){
            throw new IdPerfilNoExistenteException();
        }
        if(perfil.get().getEstado()){
            throw new IllegalStateException(); // Cambiar excepcion
        }
        perfil.get().setEstado(true);
        return perfilMapper.perfilAEstadoResp(perfilRepository.save(perfil.get()));
    }

    public PerfilAsignacionResponse asignarPerfil(Integer id, Long idUsuario){
        PerfilAsignacionResponse perfilAsignacionResponse = new PerfilAsignacionResponse();
        Optional<Perfil> perfil = perfilRepository.findById(id);
        Optional<Usuario> usuario = usuarioRepository.findById(idUsuario);
        if(perfil.isEmpty()){
            throw new IdPerfilNoExistenteException();
        }
        if(usuario.isEmpty()){
            throw new IdUsuarioNoExistenteException();
        }
        if(!perfil.get().getEstado()){
            throw new IllegalStateException("No puede asignar ningun perfil desactivado");
        }
        usuario.get().setIdPerfil(perfil.get().getId());
        usuarioRepository.save(usuario.get());
        perfilAsignacionResponse.setIdUsuario(usuario.get().getId());
        perfilAsignacionResponse.setIdPerfil(perfil.get().getId());

        return perfilAsignacionResponse;
    }

}
