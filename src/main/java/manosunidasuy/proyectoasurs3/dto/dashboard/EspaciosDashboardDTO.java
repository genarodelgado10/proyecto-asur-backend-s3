package manosunidasuy.proyectoasurs3.dto.dashboard;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EspaciosDashboardDTO {
    private Long total;
    private int activos;
    private int inactivos;
    private Long reservasTotales;
    private int reservasActivas;
    private int reservasInactivas;
}
