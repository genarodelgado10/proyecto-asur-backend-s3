package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilAsignacionResponse;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilEstadoResponse;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilRequestDTO;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.CampoNuloException;
import manosunidasuy.proyectoasurs3.exceptions.IdPerfilNoExistenteException;
import manosunidasuy.proyectoasurs3.exceptions.IdUsuarioNoExistenteException;
import manosunidasuy.proyectoasurs3.service.PerfilService;
import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@Tag(name = "05.Perfiles", description = "Gestionar perfiles de usuario")
@RequestMapping("/perfiles")
public class PerfilController {

    @Autowired
    private PerfilService perfilService;

    @Operation(
            summary = "Crear perfiles",
            description = "Registra un nuevo perfil en el sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Perfil creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PostMapping("/crear")
    public ResponseEntity<PerfilResponseDTO> crear(@RequestBody PerfilRequestDTO dto) {
        return ResponseEntity.ok(perfilService.crearPerfil(dto));
    }

    @Operation(
            summary = "Listar perfiles",
            description = "Lista todos los perfiles registrados en el sistema, Si se pasa el parámetro estado, filtra por estado (ACTIVO | INACTIVO)"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfiles listados correctamente"),
            @ApiResponse(responseCode = "400", description = "Listado inválido")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @GetMapping("/listar")
    public ResponseEntity<List<?>> listar(@RequestParam(required = false) Boolean estado,
                                                          @RequestParam(defaultValue = "0") int page,
                                                          @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(perfilService.getAllPerfilesByEstado(estado, pageable));
    }
    @Operation(summary = "Obtener perfil por ID", description = "Devuelve los datos de un perfil específico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil obtenido correctamente"),
            @ApiResponse(responseCode = "404", description = "Perfil no encontrado")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @GetMapping("/{id}")
    public ResponseEntity<PerfilResponseDTO> obtenerPerfilPorId(@PathVariable int id) {
        return ResponseEntity.ok(perfilService.obtenerPerfilPorId(id));
    }

    @Operation(
            summary = "Modificar perfiles",
            description = "Permite modificar el nombre y la descripción de perfiles"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil modificado correctamente"),
            @ApiResponse(responseCode = "400", description = "Modificación inválida")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<PerfilResponseDTO> actualizar(@PathVariable int id,
                                                        @RequestBody @Valid PerfilRequestDTO dto) {
        PerfilResponseDTO actualizado = perfilService.modificarPerfil(id, dto);
        return ResponseEntity.ok(actualizado);

    }

    @Operation(
            summary = "Eliminar perfiles",
            description = "Permite dar de baja lógica perfiles"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Perfil eliminado correctamente"),
            @ApiResponse(responseCode = "400", description = "Eliminación inválida")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        try {
            perfilService.eliminarPerfil(id);
            return ResponseEntity.ok("Perfil eliminado correctamente");
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(
            summary = "Activar Perfil",
            description = "Permite activar a un perfil desactivado"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PatchMapping("/activar/{id}")
    public ResponseEntity<PerfilEstadoResponse> actualizarEstado(@PathVariable int id){
        return ResponseEntity.ok(perfilService.actualizarEstado(id));
    }

    @Operation(
            summary = "Asignar perfil a usuario",
            description = "Permite asignar un perfil a un usuario especifico"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PatchMapping("/asignar/{idPerfil}/{idUsuario}")
    public ResponseEntity<PerfilAsignacionResponse> asignarPerfil(@PathVariable Integer idPerfil, @PathVariable Long idUsuario){
        return ResponseEntity.ok(perfilService.asignarPerfil(idPerfil,idUsuario));
    }


    @ExceptionHandler(value = IdPerfilNoExistenteException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleIdPerfilNoExistenteException(IdPerfilNoExistenteException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = CampoNuloException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleCampoNuloExceptionException(CampoNuloException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
}
