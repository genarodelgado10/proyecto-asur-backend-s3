package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.perfil.PerfilEstadoResponse;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilRequestDTO;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilResponseDTO;
import manosunidasuy.proyectoasurs3.dto.perfil.admin.PerfilResponseAdmin;
import manosunidasuy.proyectoasurs3.model.Perfil;
import org.springframework.stereotype.Component;

@Component
public class PerfilMapper {

    public Perfil requestAPerfil(PerfilRequestDTO dto) {
        Perfil perfil = new Perfil();
        perfil.setNombre(dto.getNom_perfil());
        perfil.setDescripcion(dto.getDes_perfil());
        return perfil;
    }

    public PerfilResponseDTO perfilADTO(Perfil perfil) {
        PerfilResponseDTO dto = new PerfilResponseDTO();
        dto.setNom_perfil(perfil.getNombre());
        dto.setDes_perfil(perfil.getDescripcion());
        dto.setEstado(perfil.getEstado());
        return dto;
    }

    public PerfilResponseAdmin perfilAAdminDTO(Perfil perfil){
        return PerfilResponseAdmin.builder()
                .id(perfil.getId())
                .nombre(perfil.getNombre())
                .descripcion(perfil.getDescripcion())
                .estado(perfil.getEstado())
                .build();
    }

    public PerfilEstadoResponse perfilAEstadoResp(Perfil perfil){
        PerfilEstadoResponse perfilEstadoResponse = new PerfilEstadoResponse();
        perfilEstadoResponse.setId(perfil.getId());
        perfilEstadoResponse.setEstado(perfil.getEstado());
        return perfilEstadoResponse;
    }
}
