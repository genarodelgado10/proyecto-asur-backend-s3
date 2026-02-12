package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import manosunidasuy.proyectoasurs3.dto.telefono.TelefonoRequestDTO;
import manosunidasuy.proyectoasurs3.dto.telefono.TelefonoResponseDTO;
import manosunidasuy.proyectoasurs3.service.TelefonoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "14.Teléfonos", description = "Gestionar teléfonos de contacto")
@RequestMapping("/telefonos")
public class TelefonoController {

    private final TelefonoService telefonoService;

    @Autowired
    public TelefonoController(TelefonoService telefonoService) {
        this.telefonoService = telefonoService;
    }

    @Operation(
            summary = "Agregar lista de teléfonos a un usuario",
            description = "Recibe un JSON array de teléfonos y los guarda todos para ese usuario"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Telefonos agregados con exito"),
                    @ApiResponse(responseCode = "403", description = "No tienes permisos suficientes")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PostMapping("/agregar")
    public ResponseEntity<List<TelefonoResponseDTO>> agregarLista(@RequestBody List<TelefonoRequestDTO> telefonos) {
        List<TelefonoResponseDTO> respuesta = telefonoService.agregar(telefonos);
        return ResponseEntity.ok(respuesta);
    }

    @Operation(
            summary = "Listar teléfonos por ID de usuario",
            description = "Devuelve todos los teléfonos del usuario cuyo ID se indica. Si no se pasa ID, lista todos."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado realizado con exito"),
            @ApiResponse(responseCode = "403", description = "No tienes permisos suficientes")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @GetMapping("/listar")

    public ResponseEntity<List<TelefonoResponseDTO>> listarPorPages(@RequestParam (required = false) Integer id,
                                                         @RequestParam(defaultValue = "0") int page,
                                                         @RequestParam(defaultValue = "10") int size){
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(telefonoService.listarPorIdPages(id, pageable));
    }
}
