package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import manosunidasuy.proyectoasurs3.dto.accesoFuncionalidad.AccesoFuncionalidadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.accesoFuncionalidad.AccesoFuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.IdFuncionalidadNoExistenteException;
import manosunidasuy.proyectoasurs3.exceptions.IdPerfilNoExistenteException;
import manosunidasuy.proyectoasurs3.service.AccesoFuncionalidadService;
import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/acceso-funcionalidades")
@Tag(name = "07.Acceso Funcionalidades", description = "Gestionar accesos de funcionalidades por perfil")
@RequiredArgsConstructor
public class AccesoFuncionalidadController {

    private final AccesoFuncionalidadService accesoFuncionalidadService;

    @PostMapping
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Vincular funcionalidad a un perfil")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Acceso registrado correctamente"),
            @ApiResponse(responseCode = "404", description = "Funcionalidad o perfil no existente", content = @Content),
            @ApiResponse(responseCode = "409", description = "Acceso ya existente o inactivo", content = @Content)
    })
    public ResponseEntity<AccesoFuncionalidadResponseDTO> crearAcceso(
            @Valid @RequestBody AccesoFuncionalidadRequestDTO dto) {
        AccesoFuncionalidadResponseDTO creado = accesoFuncionalidadService.crearAcceso(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{idPerfil}/{idFuncionalidad}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Modificar vínculo entre perfil y funcionalidad")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Acceso modificado correctamente"),
            @ApiResponse(responseCode = "404", description = "Perfil o funcionalidad no existente", content = @Content),
            @ApiResponse(responseCode = "409", description = "Acceso ya existente o inactivo", content = @Content)
    })
    public ResponseEntity<AccesoFuncionalidadResponseDTO> modificarAcceso(
            @PathVariable int idPerfil,
            @PathVariable int idFuncionalidad,
            @Valid @RequestBody AccesoFuncionalidadRequestDTO dto) {
        AccesoFuncionalidadResponseDTO actualizado = accesoFuncionalidadService.modificarAcceso(idPerfil, idFuncionalidad, dto);
        return ResponseEntity.ok(actualizado);
    }

    @GetMapping
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Listar accesos de funcionalidades")
    public ResponseEntity<List<AccesoFuncionalidadResponseDTO>> listarAccesos() {
        return ResponseEntity.ok(accesoFuncionalidadService.listarTodos());
    }

    @DeleteMapping
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Desvincular funcionalidad de un perfil")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Acceso eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "No existe la relación funcionalidad-perfil", content = @Content)
    })
    public ResponseEntity<Void> eliminarAcceso(@Valid @RequestBody AccesoFuncionalidadRequestDTO dto) {
        accesoFuncionalidadService.eliminarAcceso(dto.getIdPerfil(), dto.getIdFuncionalidad());
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(IdPerfilNoExistenteException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handlePerfilNoExiste(IdPerfilNoExistenteException ex) {
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }

    @ExceptionHandler(IdFuncionalidadNoExistenteException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleFuncionalidadNoExiste(IdFuncionalidadNoExistenteException ex) {
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleIllegalArgument(IllegalArgumentException ex) {
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
}
