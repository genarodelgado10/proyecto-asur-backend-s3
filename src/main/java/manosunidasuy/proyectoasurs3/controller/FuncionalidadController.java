package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.service.FuncionalidadService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionalidades")
@Tag(name = "06.Funcionalidades", description = "Gestionar funcionalidades del sistema")
public class FuncionalidadController {

    @Autowired
    private FuncionalidadService funcionalidadService;

    @PostMapping("/crear")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @Operation(summary = "Registrar una nueva funcionalidad")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Funcionalidad creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o nombre duplicado")
    })
    public ResponseEntity<FuncionalidadResponseDTO> crear(@Valid @RequestBody FuncionalidadRequestDTO dto) {
        return ResponseEntity.status(201).body(funcionalidadService.crearFuncionalidad(dto));
    }
    @GetMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @Operation(summary = "Obtener una funcionalidad por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Funcionalidad encontrada"),
            @ApiResponse(responseCode = "404", description = "Funcionalidad no encontrada")
    })
    public ResponseEntity<FuncionalidadResponseDTO> obtenerPorId(@PathVariable int id) {
        FuncionalidadResponseDTO dto = funcionalidadService.obtenerFuncionalidadPorId(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/listar")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @Operation(summary = "Listar funcionalidades con filtro opcional por estado (true = activo, false = inactivo)")
    public ResponseEntity<List<FuncionalidadResponseDTO>> listar(
            @RequestParam(required = false) Boolean estado,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        List<FuncionalidadResponseDTO> lista = funcionalidadService.listarFuncionalidadesPorEstado(estado, pageable);
        return ResponseEntity.ok(lista);
    }

    @PutMapping("/actualizar/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @Operation(summary = "Modificar una funcionalidad (sin cambiar nombre)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Funcionalidad modificada correctamente"),
            @ApiResponse(responseCode = "400", description = "Intento de cambio de nombre o datos inválidos")
    })
    public ResponseEntity<FuncionalidadResponseDTO> modificar(
            @PathVariable int id,
            @Valid @RequestBody FuncionalidadRequestDTO dto) {
        return ResponseEntity.ok(funcionalidadService.modificarFuncionalidad(id, dto));
    }

    @DeleteMapping("/eliminar/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @Operation(summary = "Eliminar (baja lógica) una funcionalidad")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Funcionalidad desactivada correctamente"),
            @ApiResponse(responseCode = "404", description = "Funcionalidad no encontrada")
    })
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        funcionalidadService.eliminarFuncionalidad(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/reactivar/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @Operation(summary = "Reactivar una funcionalidad")
    public ResponseEntity<Void> reactivar(@PathVariable int id) {
        funcionalidadService.reactivarFuncionalidad(id);
        return ResponseEntity.noContent().build();
    }
}
