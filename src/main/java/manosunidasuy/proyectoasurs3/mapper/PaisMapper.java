package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.pais.PaisResponse;
import manosunidasuy.proyectoasurs3.model.Pais;
import org.springframework.stereotype.Component;

@Component
public class PaisMapper {
    public PaisResponse PaisADTO(Pais pais){
        return PaisResponse.builder()
                .id(pais.getId())
                .nombre(pais.getNombre())
                .build();
    }
}
