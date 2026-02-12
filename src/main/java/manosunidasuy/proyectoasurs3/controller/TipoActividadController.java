package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import manosunidasuy.proyectoasurs3.dto.tipoActividad.*;
import manosunidasuy.proyectoasurs3.exceptions.CampoNuloException;
import manosunidasuy.proyectoasurs3.exceptions.IdEspacioNoExistenteException;
import manosunidasuy.proyectoasurs3.exceptions.IdTipoActNoExistenteException;
import manosunidasuy.proyectoasurs3.service.TipoActividadService;
import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "10.Tipo de Actividad", description = "Gestionar tipos de actividad")
@RequestMapping("/tipoactividad")
public class TipoActividadController {

    @Autowired
    private TipoActividadService tipoActividadService;

    @Operation(
            summary = "Crear tipo de Actividad",
            description = "Registra un nuevo tipo de Actividad en el sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tipo de Actividad creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PostMapping("/crear")
    public ResponseEntity<TipoActividadResponseDTO> crearTipoActividad(@RequestBody TipoActividadRequestDTO dto){
        return ResponseEntity.ok(tipoActividadService.crearTipoActividad(dto));
    }
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','SOCIO','NO_SOCIO')")
    @GetMapping("/obtener/{id}")
    public ResponseEntity<TipoActividadResponseDTO> obtenerPorID(@PathVariable Integer id){
        return ResponseEntity.ok(tipoActividadService.obtenerTipoActPorID(id));
    }
    @Operation(
            summary = "Listar tipos de Actividades",
            description = "Lista todos los tipos de Actividades registrados en el sistema. Si se pasa el parámetro estado, filtra por estado."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tipo de Actividad listado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','NO_SOCIO','SOCIO')")
    @GetMapping("/listar")
    public ResponseEntity<List<?>> listarTipoActividad(@RequestParam(required = false) Boolean estado,
                                                                              @RequestParam(defaultValue = "0") int page,
                                                                              @RequestParam(defaultValue = "10") int size){
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(tipoActividadService.listarTipoActividades(estado, pageable));

    }

    @Operation(
            summary = "Actualizar tipo de Actividad",
            description = "Permite actualizar la descripción de tipo de Actividad"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<TipoActividadResponseDTO> actualizarTipoActividad(@PathVariable int id,
                                                                         @RequestBody TipoActividadRequestDTO dto){
        TipoActividadResponseDTO actualizado = tipoActividadService.actualizarTipoActividad(id, dto);
        return ResponseEntity.ok(actualizado);
    }

    @Operation(
            summary = "Eliminar tipo de actividad",
            description = "Se da de baja un tipo de actividad"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Perfil eliminado correctamente"),
            @ApiResponse(responseCode = "400", description = "Eliminación inválida")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<TipoActividadResponseDelete> eliminarTipoActividad(@PathVariable int id,
                                                                             @RequestBody TipoActividadRequestDelete dto){
        tipoActividadService.eliminarTipoActividad(id,dto);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Activacion de tipo de actividad",
            description = "Permite activar un tipo de actividad previamente desactivada"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PatchMapping("/activar/{id}")
    public ResponseEntity<TipoActEstadoResponse> modificarEstado(@PathVariable int id){
        return ResponseEntity.ok(tipoActividadService.actualizarEstado(id));
    }

    @ExceptionHandler(value = CampoNuloException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleCampoNuloExceptionException(CampoNuloException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = IdTipoActNoExistenteException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleIdTipoActNoExistenteException(IdTipoActNoExistenteException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
}

