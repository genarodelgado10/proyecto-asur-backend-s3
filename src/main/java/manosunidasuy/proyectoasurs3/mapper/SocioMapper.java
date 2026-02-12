package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.socio.SocioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.socio.SocioResponseDTO;
import manosunidasuy.proyectoasurs3.dto.socio.admin.SocioResponseAdmin;
import manosunidasuy.proyectoasurs3.model.Socio;
import manosunidasuy.proyectoasurs3.model.Subcomision;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SocioMapper {
    // Convierte de DTO a entidad
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private UsuarioHeader usuarioHeader;

    public Socio requestDTO(SocioRequestDTO dto) {
        Socio socio = new Socio();
        socio.setCategoria(dto.getCategoria());
        socio.setDificultadAuditiva(dto.getDificultadAuditiva());
        socio.setLenguaSenas(dto.getLenguaSenas());
        socio.setUsuario(usuarioHeader.obtenerUsuarioHeader());
        if (dto.getIdSubcomision() != null) {
            Subcomision subcomision = new Subcomision();
            subcomision.setIdSubcomision(dto.getIdSubcomision());
            socio.setSubcomision(subcomision);
        } else {
            socio.setSubcomision(null);
        }

        return socio;
    }

    // Convierte de entidad a DTO
    public SocioResponseDTO socioDTO(Socio socio) {
        SocioResponseDTO dto = new SocioResponseDTO();
        dto.setIdUsuario(socio.getUsuario().getId());
        dto.setCategoria(socio.getCategoria());
        dto.setDificultadAuditiva(socio.getDificultadAuditiva());
        dto.setLenguaSenas(socio.getLenguaSenas());

        if (socio.getSubcomision() != null) {
            dto.setIdSubcomision(socio.getSubcomision().getIdSubcomision());
        } else {
            dto.setIdSubcomision(null);
        }

        return dto;
    }

    public SocioResponseAdmin socioAAdminDTO(Socio socio){
        return SocioResponseAdmin.builder()
                .id(socio.getId())
                .categoria(socio.getCategoria())
                .dificultadAuditiva(socio.getDificultadAuditiva())
                .lenguaSenas(socio.getLenguaSenas())
                .idUsuario(socio.getUsuario().getId())
                .idSubcomision(socio.getSubcomision() != null ? socio.getSubcomision().getIdSubcomision() : null)
                .build();
    }

    public void actualizarEntidadNuevo(Socio socio, SocioRequestDTO dto){
        socio.setCategoria(dto.getCategoria());
        socio.setDificultadAuditiva(dto.getDificultadAuditiva());
        socio.setLenguaSenas(dto.getLenguaSenas());

        if(dto.getIdSubcomision() != null){
            Subcomision s = new Subcomision();
            s.setIdSubcomision(dto.getIdSubcomision());
            socio.setSubcomision(s);
        } else {
            socio.setSubcomision(null);
        }
    }



}


