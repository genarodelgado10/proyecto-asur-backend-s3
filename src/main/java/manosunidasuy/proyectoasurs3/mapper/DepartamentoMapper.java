package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.departamento.DepartamentoResponse;
import manosunidasuy.proyectoasurs3.model.Departamento;
import org.springframework.stereotype.Component;

@Component
public class DepartamentoMapper {
    public DepartamentoResponse DepartADTO(Departamento departamento){
        return DepartamentoResponse.builder()
                .id(departamento.getId())
                .nombre(departamento.getNombre())
                .build();
    }
}
