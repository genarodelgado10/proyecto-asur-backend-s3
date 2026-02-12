package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import manosunidasuy.proyectoasurs3.dto.ciudad.CiudadResponse;
import manosunidasuy.proyectoasurs3.service.CiudadService;
import org.eclipse.angus.mail.iap.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/ciudad")
public class CiudadController {
    @Autowired
    private CiudadService ciudadService;
    @GetMapping("/listar")
    public ResponseEntity<List<CiudadResponse>> listadoCiudad(){
        return ResponseEntity.ok(ciudadService.listadoCiudad());
    }
    @GetMapping("/obtener/{id}")
    public ResponseEntity<CiudadResponse> obtenerCiudad(@PathVariable Integer id){
        return ResponseEntity.ok(ciudadService.obtenerCiudad(id));
    }
}
