package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import manosunidasuy.proyectoasurs3.exceptions.*;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import manosunidasuy.proyectoasurs3.dto.inscripcionactividad.InsActividadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.inscripcionactividad.InsActividadResponseDTO;
import manosunidasuy.proyectoasurs3.model.InscripcionActividad;
import manosunidasuy.proyectoasurs3.service.InsActividadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@Tag(name = "09.Inscripción a Actividad", description = "Gestionar inscripciones a actividades")
@RequestMapping("/inscripcion")
public class InsActividadController {
    @Autowired
    private InsActividadService insActividadService;

    @Operation(
            summary = "Inscripción a una actividad",
            description = "Crea una nueva inscripción del usuario a una actividad existente."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Inscripción creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','SOCIO','NOSOCIO')")
    @PostMapping("/crear")
    public ResponseEntity<InsActividadResponseDTO> inscripcionActividad(@RequestBody InsActividadRequestDTO dto) {
        return ResponseEntity.ok(insActividadService.crearInscripcion(dto));
    }

    @Operation(
            summary = "Listar inscripciones/cancelaciones con filtros",
            description = "Devuelve una lista paginada de inscripciones y/o cancelaciones realizadas dentro de un rango de fechas. Se puede filtrar por nombre de actividad, nombre de tipo de actividad y estado de cancelación."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Inscripción listada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','SOCIO','NO_SOCIO')")
    @GetMapping("/listar/filtro")
    public ResponseEntity<List<InsActividadResponseDTO>> listarInscripciones(@RequestParam(required = false) LocalDate fechaInicio,
                                                                         @RequestParam(required = false) LocalDate fechaFin,
                                                                         @RequestParam(required = false) Boolean cancelacion,
                                                                         @RequestParam(required = false) String nomActividades,
                                                                         @RequestParam(required = false) String nomTipoActividad,
                                                                         @RequestParam(defaultValue = "0") int page,
                                                                         @RequestParam(defaultValue = "10") int size){
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(insActividadService.listarInscripciones(fechaInicio,fechaFin,cancelacion, nomActividades, nomTipoActividad,pageable));
    }

    @Operation(
            summary = "Eliminar inscripción del usuario autenticado",
            description = "Marca como cancelada una inscripción del usuario autenticado. Solo se permite cancelar inscripciones propias."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Inscripción eliminada correctamente"),
            @ApiResponse(responseCode = "400", description = "Eliminación inválida")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','SOCIO','NOSOCIO')")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> deleteInscripcionPropia(@PathVariable Long id) {
        insActividadService.eliminarInscripcionPropia(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Eliminar inscripción de un usuario a una actividad",
            description = "Permite a administradores o auxiliares administrativos cancelar una inscripción específica de un usuario a una actividad."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Inscripción eliminada correctamente"),
            @ApiResponse(responseCode = "400", description = "Eliminación inválida")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @DeleteMapping("/eliminar/{idUsuario}/{idActividad}")
    public ResponseEntity<Void> deleteInscripcion(@PathVariable Long idUsuario, @PathVariable Long idActividad) {
        InscripcionActividad.usuarioActividadIdPK idCompuesta = new InscripcionActividad.usuarioActividadIdPK(idUsuario, idActividad);
        insActividadService.eliminarInscripcion(idCompuesta);
        return ResponseEntity.noContent().build();
    }

    //Excepciones Personalizadas

    @ExceptionHandler(value = ActividadNoEncontradaException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleActividadNoEncontrada(ActividadNoEncontradaException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = FechaInscripcionException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleFechaInscripcion(FechaInscripcionException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = InscripcionNoEncontradaException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleInscripcionNoEncontrada(InscripcionNoEncontradaException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = UsuarioInscriptoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleUsuarioInscripto(UsuarioInscriptoException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = InscripcionException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleInscripcionException(InscripcionException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }

}
