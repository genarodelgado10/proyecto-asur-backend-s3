package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.pais.PaisResponse;
import manosunidasuy.proyectoasurs3.mapper.PaisMapper;
import manosunidasuy.proyectoasurs3.model.Pais;
import manosunidasuy.proyectoasurs3.repository.PaisRepository;
import manosunidasuy.proyectoasurs3.utils.AuditIgnore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AuditIgnore
public class PaisService {
    @Autowired
    private PaisRepository paisRepository;
    @Autowired
    private PaisMapper paisMapper;
    public List<PaisResponse> listadoPaises(){
        List<Pais> paisesEntitys = paisRepository.findAll();
        return paisesEntitys.stream().map(pais -> paisMapper.PaisADTO(pais)).toList();
    }
    public PaisResponse obtenerPais(Integer id){
        return paisMapper.PaisADTO(paisRepository.findById(id).get());
    }
}
