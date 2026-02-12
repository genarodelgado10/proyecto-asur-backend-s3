package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import manosunidasuy.proyectoasurs3.dto.departamento.DepartamentoResponse;
import manosunidasuy.proyectoasurs3.service.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/departamento")
public class DepartamentoController {
    @Autowired
    private DepartamentoService departamentoService;
    @GetMapping("/listar")
    public ResponseEntity<List<DepartamentoResponse>> listarDepartamentos(){
        return ResponseEntity.ok(departamentoService.listadoDepart());
    }
    @GetMapping("/obtener/{id}")
    public ResponseEntity<DepartamentoResponse> obtenerDepartamento(@PathVariable Integer id){
        return ResponseEntity.ok(departamentoService.obtenerDepartamento(id));
    }
}
