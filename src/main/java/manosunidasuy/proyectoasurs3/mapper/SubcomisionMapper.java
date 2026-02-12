package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.subcomision.SubcomisionRequest;
import manosunidasuy.proyectoasurs3.dto.subcomision.SubcomisionResponse;
import manosunidasuy.proyectoasurs3.dto.subcomision.admin.SubcomisionResponseAdmin;
import manosunidasuy.proyectoasurs3.model.Subcomision;
import org.springframework.stereotype.Component;

@Component
public class SubcomisionMapper {
    public Subcomision dtoASubcom(SubcomisionRequest request){
        return Subcomision.builder()
                .nombre(request.getNombre())
                .descripcion(request.getDescripcion())
                .build();
    }
    public SubcomisionResponse subcomAResp(Subcomision subcomision){
        return SubcomisionResponse.builder()
                .nombre(subcomision.getNombre())
                .descripcion(subcomision.getDescripcion())
                .build();
    }
    public SubcomisionResponseAdmin subcomAAdminDTO(Subcomision subcomision){
        return SubcomisionResponseAdmin.builder()
                .id(subcomision.getIdSubcomision())
                .nombre(subcomision.getNombre())
                .descripcion(subcomision.getDescripcion())
                .build();
    }
}
