package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import manosunidasuy.proyectoasurs3.dto.pais.PaisResponse;
import manosunidasuy.proyectoasurs3.repository.PaisRepository;
import manosunidasuy.proyectoasurs3.service.PaisService;
import org.eclipse.angus.mail.iap.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pais")
public class PaisController {
    @Autowired
    private PaisService paisService;

    @GetMapping("/listar")
    public ResponseEntity<List<PaisResponse>> listadoPaises(){
        return ResponseEntity.ok(paisService.listadoPaises());
    }
    @GetMapping("/obtener/{id}")
    public ResponseEntity<PaisResponse> obtenerPais(@PathVariable Integer id){
        return ResponseEntity.ok(paisService.obtenerPais(id));
    }
}
