package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.ciudad.CiudadResponse;
import manosunidasuy.proyectoasurs3.mapper.CiudadMapper;
import manosunidasuy.proyectoasurs3.model.Ciudad;
import manosunidasuy.proyectoasurs3.repository.CiudadRepository;
import manosunidasuy.proyectoasurs3.utils.AuditIgnore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@AuditIgnore
@Service
public class CiudadService {
    @Autowired
    private CiudadRepository ciudadRepository;
    @Autowired
    private CiudadMapper ciudadMapper;
    public List<CiudadResponse> listadoCiudad(){
        List<Ciudad> listCiudadEntity = ciudadRepository.findAll();
        return listCiudadEntity.stream().map(ciudad -> ciudadMapper.CiudadADTO(ciudad)).toList();
    }
    public CiudadResponse obtenerCiudad(Integer id){
        return ciudadMapper.CiudadADTO(ciudadRepository.findById(id).get());
    }
}
