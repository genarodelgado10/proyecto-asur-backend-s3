package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import manosunidasuy.proyectoasurs3.model.AudUsuario;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.service.AuditoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SecurityRequirement(name = "bearerAuth")
@PreAuthorize("hasAnyRole('ADMIN')")
@RestController
@Tag(name = "16.Auditorias", description = "Gestionar auditorías del sistema")
@RequestMapping("/auditorias")
public class AuditoriaController {

    @Autowired
    private AuditoriaService auditoriaService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Operation(
            summary = "Listar auditorias",
            description = "Lista las auditorias registradas del sistema"
    )
    @GetMapping("/listar")
    public ResponseEntity<List<AudUsuario>> listar(
            @RequestParam(required = false) Integer id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(auditoriaService.listar(id, pageable));
    }

    @GetMapping("/usuarios/mapa-id-nombre")
    public ResponseEntity<Map<Integer, String>> obtenerMapaUsuarios() {
        return ResponseEntity.ok(auditoriaService.obtenerMapaUsuarios());
    }

}
