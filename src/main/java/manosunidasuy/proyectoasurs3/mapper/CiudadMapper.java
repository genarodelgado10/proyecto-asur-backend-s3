package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.ciudad.CiudadResponse;
import manosunidasuy.proyectoasurs3.model.Ciudad;
import org.springframework.stereotype.Component;

@Component
public class CiudadMapper {
    public CiudadResponse CiudadADTO(Ciudad ciudad){
        return CiudadResponse.builder()
                .id(ciudad.getId())
                .nombre(ciudad.getNombre())
                .build();
    }
}
