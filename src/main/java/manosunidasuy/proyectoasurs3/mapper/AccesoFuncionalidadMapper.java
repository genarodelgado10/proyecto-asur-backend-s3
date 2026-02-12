package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.accesoFuncionalidad.AccesoFuncionalidadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.accesoFuncionalidad.AccesoFuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilResponseDTO;
import manosunidasuy.proyectoasurs3.model.AccesoFuncionalidad;
import manosunidasuy.proyectoasurs3.model.Funcionalidad;
import manosunidasuy.proyectoasurs3.model.Perfil;
import org.springframework.stereotype.Component;

@Component
public class AccesoFuncionalidadMapper {

    // Para creación
    public AccesoFuncionalidad toEntity(Perfil perfil, Funcionalidad funcionalidad) {
        return AccesoFuncionalidad.builder()
                .id(new AccesoFuncionalidad.AccesoFuncionalidadId(perfil.getId(), funcionalidad.getId()))
                .perfil(perfil)
                .funcionalidad(funcionalidad)
                .build();
    }

    // Para respuesta individual
    public AccesoFuncionalidadResponseDTO toResponseDTO(PerfilResponseDTO perfilDTO, FuncionalidadResponseDTO funcionalidadDTO) {
        AccesoFuncionalidadResponseDTO response = new AccesoFuncionalidadResponseDTO();
        response.setPerfil(perfilDTO);
        response.setFuncionalidad(funcionalidadDTO);
        return response;
    }

    // Para usar en stream().map() sin DTOs intermedios
    public AccesoFuncionalidadResponseDTO toResponseDTO(AccesoFuncionalidad acceso) {
        return AccesoFuncionalidadResponseDTO.builder()
                .perfil(PerfilResponseDTO.builder()
                        .nom_perfil(acceso.getPerfil().getNombre())
                        .des_perfil(acceso.getPerfil().getDescripcion())
                        .estado(acceso.getPerfil().getEstado())
                        .build())
                .funcionalidad(FuncionalidadResponseDTO.builder()
                        .id(acceso.getFuncionalidad().getId())
                        .nombre(acceso.getFuncionalidad().getNombre())
                        .descripcion(acceso.getFuncionalidad().getDescripcion())
                        .estado(acceso.getFuncionalidad().getEstado())
                        .build())
                .build();
    }
}
