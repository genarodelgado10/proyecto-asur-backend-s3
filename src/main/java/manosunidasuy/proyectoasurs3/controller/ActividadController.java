package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import manosunidasuy.proyectoasurs3.dto.actividad.*;
import manosunidasuy.proyectoasurs3.exceptions.*;
import manosunidasuy.proyectoasurs3.service.ActividadService;
import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@Tag(name = "08.Actividades", description = "Gestionar actividades institucionales")
@RequestMapping("/actividades")
public class ActividadController {
    @Autowired
    private ActividadService actividadService;

    @Operation(
            summary = "Crear actividades",
            description = "Registra una nueva actividad"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Actividad creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PostMapping("/crear")
    public ResponseEntity<ActividadResponseDTO> crearActividad(@Valid @RequestBody ActividadRequestDTO dto) {
        return ResponseEntity.ok(actividadService.crearActividad(dto));
    }

    @Operation(
            summary = "Listar actividades con filtros",
            description = "Lista todas las actividades segun el filtro registradas en el sistema"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','NO_SOCIO','SOCIO')")
    @GetMapping("/listar/filtro")
    public ResponseEntity<List<?>> listarFiltro(@RequestParam(required = false) Boolean estado,
                                                        @RequestParam(required = false) Integer idTipoActividad,
                                                        @RequestParam(required = false) LocalDate fecha,
                                                        @RequestParam(required = false) Integer costo,
                                                        @RequestParam(required = false) String nomActividad,
                                                        @RequestParam(required = false) Boolean inscripcion,
                                                        @RequestParam(defaultValue = "0") int pageNumber,
                                                        @RequestParam(defaultValue = "10")int pageSize){
        return ResponseEntity.ok(actividadService.listarActividades(nomActividad,idTipoActividad, fecha,costo,estado,inscripcion,pageNumber,pageSize));

    }

    @Operation(
            summary = "Actualizar actividad",
            description = "Permite actualizar datos de la actividad que se encuentra en el sistema"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<ActividadResponseUpdate> actualizarActividad(@PathVariable Long id,
                                                                       @Valid @RequestBody ActividadRequestUpdate dto) {

        ActividadResponseUpdate actualizado = actividadService.modificarActividad(id, dto);
        return ResponseEntity.ok(actualizado);
    }
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','SOCIO', 'NO_SOCIO')")
    @GetMapping("/me")
    public ResponseEntity<List<ActividadResponseDTO>> misActividades(){
        return ResponseEntity.ok(actividadService.misActividades());
    }
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','NO_SOCIO','SOCIO')")
    @GetMapping("/obtenerID")
    public ResponseEntity<IdActividadDTO> obtenerID(@RequestParam String nombre){
        return ResponseEntity.ok(actividadService.obtenerIdActividadPorNombre(nombre));
    }
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','NO_SOCIO','SOCIO')")
    @GetMapping("/obtener/{id}")
    public ResponseEntity<ActividadResponseDTO> obtener(@PathVariable Long id){
        return ResponseEntity.ok(actividadService.obtenerPorId(id));
    }

    @Operation(
            summary = "Eliminar actividad",
            description = "Se da de baja una actividad"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarActividad(@PathVariable Long id) {
        actividadService.eliminarActividad(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Activar actividad",
            description = "Permite activar una actividad"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PatchMapping("/activar/{id}")
    public ResponseEntity<ActividadEstadoResponse> actualizarEstado(@PathVariable Long id){
        return ResponseEntity.ok(actividadService.modificarEstado(id));
    }

    // Excepciones personalizadas

    @ExceptionHandler(value = ActividadNoEncontradaException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleActividadNoEncontrada(ActividadNoEncontradaException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = ActividadPagoException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleActividadPagoException(ActividadPagoException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = DuracionException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleDuracionException(DuracionException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = FechaActividadException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleFechaActividadException(FechaActividadException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = FechaInscripcionException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleFechaInscripcionException(FechaInscripcionException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = UsuarioNoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleUsuarioNoEncontrado(UsuarioNoEncontradoException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = EspacioNoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleEspacioNoEncontrado(EspacioNoEncontradoException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = TipoActividadNoEncontradaException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleTipoActividadNoEncontrada(TipoActividadNoEncontradaException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = ActividadException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleActividad(ActividadException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
}
