package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.espacio.EspacioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.espacio.EspacioResponseDTO;
import manosunidasuy.proyectoasurs3.dto.espacio.EspacioUpdateRequestDTO;
import manosunidasuy.proyectoasurs3.dto.espacio.admin.EspacioResponseAdmin;
import manosunidasuy.proyectoasurs3.model.Espacio;
import org.springframework.stereotype.Component;

@Component
public class EspacioMapper {

public Espacio requestAEspacio(EspacioRequestDTO dto){
    Espacio espacio = new Espacio();
    espacio.setNombre(dto.getNombre());
    espacio.setCapacidad(dto.getCapacidad());
    espacio.setPrecio_no_socio(dto.getPrecio_no_socio());
    espacio.setPrecio_socio(dto.getPrecio_socio());
    espacio.setVigprecio(dto.getVigprecio());
    espacio.setObservacion(dto.getObservacion());
    return espacio;
}

public EspacioResponseDTO espacioADTO(Espacio espacio){
    EspacioResponseDTO dto = new EspacioResponseDTO();
    dto.setId(espacio.getId());
    dto.setNombre(espacio.getNombre());
    dto.setCapacidad(espacio.getCapacidad());
    dto.setPrecio_socio(espacio.getPrecio_socio());
    dto.setPrecio_no_socio(espacio.getPrecio_no_socio());
    dto.setVigprecio(espacio.getVigprecio());
    dto.setObservacion(espacio.getObservacion());
    dto.setEstado(espacio.getEstado());
    return dto;
}

public EspacioResponseAdmin espacioAAdminDTO(Espacio espacio){
    return EspacioResponseAdmin.builder()
            .id(espacio.getId())
            .capacidad(espacio.getCapacidad())
            .observacion(espacio.getObservacion())
            .precioNoSocio(espacio.getPrecio_no_socio())
            .precioSocio(espacio.getPrecio_socio())
            .vigPrecio(espacio.getVigprecio())
            .nombre(espacio.getNombre())
            .estado(espacio.getEstado())
            .build();
}

public void requestAEspacioUpdate(EspacioUpdateRequestDTO dto, Espacio espacio){
    espacio.setCapacidad(dto.getCapacidad());
    espacio.setPrecio_no_socio(dto.getPrecio_no_socio());
    espacio.setPrecio_socio(dto.getPrecio_socio());
    espacio.setVigprecio(dto.getVigprecio());
    espacio.setObservacion(dto.getObservacion());
}

}
