package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.tipoActividad.*;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.exceptions.IdTipoActNoExistenteException;
import manosunidasuy.proyectoasurs3.mapper.TipoActividadMapper;
import manosunidasuy.proyectoasurs3.model.TipoActividad;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.TipoActividadRepository;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import manosunidasuy.proyectoasurs3.validaciones.ValidarCampos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TipoActividadService {
    @Autowired
    private TipoActividadRepository tipoActividadRepository;
    @Autowired
    private TipoActividadMapper tipoActividadMapper;
    @Autowired
    private UsuarioHeader usuarioHeader;

    public TipoActividadResponseDTO crearTipoActividad(TipoActividadRequestDTO dto) {
        ValidarCampos.validarCampos(dto);
        TipoActividad tipoActividad = tipoActividadMapper.requestToTipoAct(dto);
        if(tipoActividad.getEstado() == null){
            tipoActividad.setEstado(false);
        }
        tipoActividad = tipoActividadRepository.save(tipoActividad);
        return tipoActividadMapper.tipoActToPerfil(tipoActividad);
    }

    public List<?> listarTipoActividades(Boolean estado, Pageable pageable) {
        Usuario user = usuarioHeader.obtenerUsuarioHeader();
        Page<TipoActividad> tipoActividadPage;
        if(estado == null){
            tipoActividadPage = tipoActividadRepository.findAll(pageable);
        } else {
            tipoActividadPage = tipoActividadRepository.findByEstado(estado, pageable);
        }
        if(user.getTipoUsuario() == TipoUsuario.ADMIN){
            return tipoActividadPage.stream().map(tipoActividad -> tipoActividadMapper.
                    tipoActAAdmin(tipoActividad)).collect(Collectors.toList());
        } else {
            return tipoActividadPage.stream().map(tipoActividad -> tipoActividadMapper.
                    tipoActToPerfil(tipoActividad)).collect(Collectors.toList());
        }
    }
    public TipoActividadResponseDTO obtenerTipoActPorID(Integer id){
        Optional<TipoActividad> tipoActividad = tipoActividadRepository.findById(id);
        return tipoActividadMapper.tipoActToPerfil(tipoActividad.get());
    }

    public TipoActividadResponseDTO actualizarTipoActividad(int id, TipoActividadRequestDTO dto) {
        ValidarCampos.validarCampos(dto);
        return tipoActividadRepository.findById(id)
                .map(tipoActividad -> {
                    tipoActividad.setNombre(dto.getTipo_act_nombre());
                    tipoActividad.setDescripcion(dto.getTipo_act_descripcion());
                    tipoActividadRepository.save(tipoActividad);
                    return tipoActividadMapper.tipoActToPerfil(tipoActividad);
                })
                .orElseThrow(IdTipoActNoExistenteException::new);
    }

    public void eliminarTipoActividad(int id, TipoActividadRequestDelete dto) {
        Optional<TipoActividad> tipoActividad = tipoActividadRepository.findById(id);
        if(tipoActividad.isEmpty()){
            throw new IdTipoActNoExistenteException();
        }

        if (tipoActividad.get().getEstado()) {
            tipoActividad.map(delete -> {
                delete.setFecBaja(dto.getFec_baja());
                delete.setRazonBaja(dto.getRaz_baja());
                delete.setComentario(dto.getComentario());
                delete.setEstado(false);
                return delete;
            });
            tipoActividadRepository.save(tipoActividad.get());
        } else {
            throw new IllegalStateException("El tipo de Actividad con id:" + id + " ya se encuentra inactivo");
        }
    }

    public TipoActEstadoResponse actualizarEstado(int id){
        Optional<TipoActividad> tipoActividad = tipoActividadRepository.findById(id);
        if(tipoActividad.isEmpty()){
            throw new IdTipoActNoExistenteException();
        }
        if(tipoActividad.get().getEstado()){
            throw new IllegalStateException(); // Cambiar excepcion
        }
        tipoActividad.get().setEstado(true);
        tipoActividad.get().setRazonBaja(null);
        tipoActividad.get().setComentario(null);
        tipoActividad.get().setFecBaja(null);
        return tipoActividadMapper.tipoActAEstadoResp(tipoActividad.get());
    }


}
