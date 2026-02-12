package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.model.Funcionalidad;
import org.springframework.stereotype.Component;

@Component
public class FuncionalidadMapper {

    public static Funcionalidad toEntity(FuncionalidadRequestDTO dto) {
        return Funcionalidad.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .estado(dto.getEstado())
                .build();
    }

    public static FuncionalidadResponseDTO toDTO(Funcionalidad entidad) {
        FuncionalidadResponseDTO dto = new FuncionalidadResponseDTO();
        dto.setId(entidad.getId());
        dto.setNombre(entidad.getNombre());
        dto.setDescripcion(entidad.getDescripcion());
        dto.setEstado(entidad.getEstado());
        return dto;
    }
}
