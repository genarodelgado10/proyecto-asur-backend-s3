package manosunidasuy.proyectoasurs3.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActividadDashboardDTO {
    private long total;
    private int inactivas;
    private int activas;
    private int finalizadas;
    private int proximas;
    private long totalInscripciones;
    private int inscripcionesActivas;
    private int inscripcionesCanceladas;
}
