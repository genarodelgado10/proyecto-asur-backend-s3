package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.departamento.DepartamentoResponse;
import manosunidasuy.proyectoasurs3.mapper.DepartamentoMapper;
import manosunidasuy.proyectoasurs3.model.Departamento;
import manosunidasuy.proyectoasurs3.repository.DepartamentoRepository;
import manosunidasuy.proyectoasurs3.utils.AuditIgnore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AuditIgnore
public class DepartamentoService {
    @Autowired
    private DepartamentoRepository departamentoRepository;
    @Autowired
    private DepartamentoMapper departamentoMapper;

    public List<DepartamentoResponse> listadoDepart(){
        List<Departamento> listDepartEntity = departamentoRepository.findAll();
        return listDepartEntity.stream().map(departamento -> departamentoMapper.DepartADTO(departamento)).toList();
    }
    public DepartamentoResponse obtenerDepartamento(Integer id){
        return departamentoMapper.DepartADTO(departamentoRepository.findById(id).get());
    }
}
