package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.telefono.TelefonoRequestDTO;
import manosunidasuy.proyectoasurs3.dto.telefono.TelefonoResponseDTO;
import manosunidasuy.proyectoasurs3.model.Telefono;
import manosunidasuy.proyectoasurs3.model.Telefono.TelefonoId;

public class TelefonoMapper {

    public static Telefono toEntity(TelefonoRequestDTO dto) {

        TelefonoId id = TelefonoId.builder()
                .idUsuario(dto.getId().getIdUsuario())
                .nroTelefono(dto.getId().getNroTelefono())
                .tipoTelefono(dto.getId().getTipoTelefono())
                .build();

        return Telefono.builder()
                .id(id)
                .build();
    }

    public static TelefonoResponseDTO toResponseDTO(Telefono telefono) {


        TelefonoResponseDTO.TelefonoIdDTO idDto = TelefonoResponseDTO.TelefonoIdDTO.builder()
                .nroTelefono(telefono.getId().getNroTelefono())
                .tipoTelefono(telefono.getId().getTipoTelefono())
                .build();

        return TelefonoResponseDTO.builder()
                .id(idDto)
                .build();
    }
}
