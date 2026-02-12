package manosunidasuy.proyectoasurs3.service;

import lombok.RequiredArgsConstructor;
import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilResponseDTO;
import manosunidasuy.proyectoasurs3.dto.accesoFuncionalidad.AccesoFuncionalidadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.accesoFuncionalidad.AccesoFuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.IdFuncionalidadNoExistenteException;
import manosunidasuy.proyectoasurs3.exceptions.IdPerfilNoExistenteException;
import manosunidasuy.proyectoasurs3.mapper.AccesoFuncionalidadMapper;
import manosunidasuy.proyectoasurs3.mapper.FuncionalidadMapper;
import manosunidasuy.proyectoasurs3.mapper.PerfilMapper;
import manosunidasuy.proyectoasurs3.model.AccesoFuncionalidad;
import manosunidasuy.proyectoasurs3.model.Funcionalidad;
import manosunidasuy.proyectoasurs3.model.Perfil;
import manosunidasuy.proyectoasurs3.model.AccesoFuncionalidad.AccesoFuncionalidadId;
import manosunidasuy.proyectoasurs3.repository.AccesoFuncionalidadRepository;
import manosunidasuy.proyectoasurs3.repository.FuncionalidadRepository;
import manosunidasuy.proyectoasurs3.repository.PerfilRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccesoFuncionalidadService {

    private final AccesoFuncionalidadRepository accesoFuncionalidadRepository;
    private final PerfilRepository perfilRepository;
    private final FuncionalidadRepository funcionalidadRepository;
    private final AccesoFuncionalidadMapper accesoFuncionalidadMapper;
    private final PerfilMapper perfilMapper;
    private final FuncionalidadMapper funcionalidadMapper;

    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = false)
    public AccesoFuncionalidadResponseDTO crearAcceso(AccesoFuncionalidadRequestDTO dto) {
        int idPerfil = dto.getIdPerfil();
        int idFuncionalidad = dto.getIdFuncionalidad();

        Perfil perfil = perfilRepository.findById(idPerfil)
                .orElseThrow(IdPerfilNoExistenteException::new);
        Funcionalidad funcionalidad = funcionalidadRepository.findById(idFuncionalidad)
                .orElseThrow(IdFuncionalidadNoExistenteException::new);

        if (!perfil.getEstado()) {
            throw new IllegalArgumentException("No se puede vincular un perfil inactivo.");
        }
        if (!funcionalidad.getEstado()) {
            throw new IllegalArgumentException("No se puede vincular una funcionalidad inactiva.");
        }

        AccesoFuncionalidadId idCompuesta = new AccesoFuncionalidadId(idPerfil, idFuncionalidad);
        if (accesoFuncionalidadRepository.existsById(idCompuesta)) {
            throw new IllegalArgumentException("El acceso ya existe entre ese perfil y funcionalidad.");
        }

        AccesoFuncionalidad acceso = AccesoFuncionalidad.builder()
                .id(idCompuesta)
                .perfil(perfil)
                .funcionalidad(funcionalidad)
                .build();

        accesoFuncionalidadRepository.save(acceso);


        return accesoFuncionalidadMapper.toResponseDTO(acceso);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = false)
    public AccesoFuncionalidadResponseDTO modificarAcceso(int idPerfil,
                                                          int idFuncionalidad,
                                                          AccesoFuncionalidadRequestDTO dto) {
        AccesoFuncionalidadId idActual = new AccesoFuncionalidadId(idPerfil, idFuncionalidad);

        AccesoFuncionalidad existente = accesoFuncionalidadRepository.findById(idActual)
                .orElseThrow(() -> new IllegalArgumentException("El acceso a modificar no existe."));

        int nuevoIdFuncionalidad = dto.getIdFuncionalidad();
        if (idFuncionalidad == nuevoIdFuncionalidad) {
            return accesoFuncionalidadMapper.toResponseDTO(existente);
        }

        Perfil perfil = perfilRepository.findById(idPerfil)
                .orElseThrow(IdPerfilNoExistenteException::new);
        Funcionalidad nuevaFuncionalidad = funcionalidadRepository.findById(nuevoIdFuncionalidad)
                .orElseThrow(IdFuncionalidadNoExistenteException::new);

        if (!perfil.getEstado()) {
            throw new IllegalArgumentException("No se puede vincular un perfil inactivo.");
        }
        if (!nuevaFuncionalidad.getEstado()) {
            throw new IllegalArgumentException("No se puede vincular una funcionalidad inactiva.");
        }

        AccesoFuncionalidadId nuevoId = new AccesoFuncionalidadId(idPerfil, nuevoIdFuncionalidad);
        if (accesoFuncionalidadRepository.existsById(nuevoId)) {
            throw new IllegalArgumentException("Ya existe un acceso con el nuevo ID de funcionalidad.");
        }


        accesoFuncionalidadRepository.deleteById(idActual);

        AccesoFuncionalidad nuevoAcceso = AccesoFuncionalidad.builder()
                .id(nuevoId)
                .perfil(perfil)
                .funcionalidad(nuevaFuncionalidad)
                .build();

        accesoFuncionalidadRepository.save(nuevoAcceso);

        return accesoFuncionalidadMapper.toResponseDTO(nuevoAcceso);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = false)
    public void eliminarAcceso(int idPerfil, int idFuncionalidad) {
        AccesoFuncionalidadId id = new AccesoFuncionalidadId(idPerfil, idFuncionalidad);
        if (!accesoFuncionalidadRepository.existsById(id)) {
            throw new IllegalArgumentException("El acceso que se desea eliminar no existe.");
        }
        accesoFuncionalidadRepository.deleteById(id);
    }

    @Transactional
    public List<AccesoFuncionalidadResponseDTO> listarTodos() {
        List<AccesoFuncionalidad> lista = accesoFuncionalidadRepository.findAll();
        return lista.stream()
                .map(accesoFuncionalidadMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}
