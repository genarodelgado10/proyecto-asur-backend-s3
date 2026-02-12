package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.subcomision.SubcomisionRequest;
import manosunidasuy.proyectoasurs3.dto.subcomision.SubcomisionResponse;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.mapper.SubcomisionMapper;
import manosunidasuy.proyectoasurs3.model.Subcomision;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.SubcomisionesRepository;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import manosunidasuy.proyectoasurs3.validaciones.ValidarCampos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SubcomisionesService {
    @Autowired
    private SubcomisionMapper subcomisionMapper;
    @Autowired
    private SubcomisionesRepository subcomisionesRepository;
    @Autowired
    private UsuarioHeader usuarioHeader;

    public SubcomisionResponse crearSubcomision(SubcomisionRequest subcomisionRequest){
        //Crear validacion para que no cree una subcomision que ya exista
        ValidarCampos.validarCampos(subcomisionRequest);
        return subcomisionMapper.subcomAResp(subcomisionesRepository.save(subcomisionMapper.dtoASubcom(subcomisionRequest)));
    }
    public List<?> listarSubcomisiones(Pageable pageable){
        Usuario user = usuarioHeader.obtenerUsuarioHeader();
        if(user.getTipoUsuario() == TipoUsuario.ADMIN){
            return subcomisionesRepository.findAll(pageable).stream().map(subcomision -> subcomisionMapper.subcomAAdminDTO(subcomision)).collect(Collectors.toList());
        } else {
            return subcomisionesRepository.findAll(pageable).stream().map(subcomision -> subcomisionMapper.subcomAResp(subcomision)).collect(Collectors.toList());
        }
    }
    public void eliminarSubcomision(int id){
        Optional<Subcomision> subcomision = subcomisionesRepository.findById(id);
        if(subcomision.isPresent()){
            subcomisionesRepository.delete(subcomision.get());
        } else {
            throw new NullPointerException();
        }
    }

}
