package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import manosunidasuy.proyectoasurs3.dto.dashboard.ActividadDashboardDTO;
import manosunidasuy.proyectoasurs3.dto.dashboard.EspaciosDashboardDTO;
import manosunidasuy.proyectoasurs3.dto.dashboard.UserDashboardDTO;
import manosunidasuy.proyectoasurs3.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SecurityRequirement(name = "bearerAuth")
@PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
@RequestMapping("/dashboard")
public class DashboardController {
    @Autowired
    private DashboardService dashboardService;
    @GetMapping("/usuarios")
    public ResponseEntity<UserDashboardDTO> obtenerUsuarios(){
        return ResponseEntity.ok(dashboardService.obtenerDatosUser());
    }
    @GetMapping("/actividades")
    public ResponseEntity<ActividadDashboardDTO> obtenerActividades(){
        return ResponseEntity.ok(dashboardService.obtenerDatosActividad());
    }
    @GetMapping("/espacios")
    public ResponseEntity<EspaciosDashboardDTO> obtenerEspacios(){
        return ResponseEntity.ok(dashboardService.obtenerDatosEspacios());
    }
}
