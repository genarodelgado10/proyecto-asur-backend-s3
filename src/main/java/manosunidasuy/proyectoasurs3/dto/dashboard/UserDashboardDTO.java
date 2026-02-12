package manosunidasuy.proyectoasurs3.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDashboardDTO {
    private Long total;
    private int socios;
    private int noSocios;
    private int auxiliares;
    private int activados;
    private int desactivados;

}
