package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import manosunidasuy.proyectoasurs3.dto.espacio.EspacioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.espacio.EspacioResponseDTO;
import manosunidasuy.proyectoasurs3.dto.espacio.EspacioUpdateRequestDTO;
import manosunidasuy.proyectoasurs3.exceptions.*;
import manosunidasuy.proyectoasurs3.service.EspacioService;
import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@Tag(name = "11.Espacios",description = "Gestionar espacios físicos")
@RequestMapping("/espacios")
public class EspacioController {

    @Autowired
    private EspacioService espacioService;

    @Operation(
            summary = "Crear Espacio",
            description = "Registra un nuevo espacio en el sistema"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Espacio creado exitosamente"),
            @ApiResponse(responseCode = "400" , description = "Datos inválidos")
    })

    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PostMapping("/crear")
    public ResponseEntity<EspacioResponseDTO> crear(@Valid @RequestBody EspacioRequestDTO dto) {
        return ResponseEntity.ok(espacioService.crearEspacio(dto));
    }

    @GetMapping("/obtener/{id}")
    public ResponseEntity<EspacioResponseDTO> obtenerPorID(@PathVariable Integer id){
        return ResponseEntity.ok(espacioService.obtenerEspPorID(id));
    }

    @Operation(
            summary = "Listar espacios con filtros",
            description = "Lista espacios según estado y/o parte del nombre"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Espacios filtrados correctamente"),
            @ApiResponse(responseCode = "400", description = "Parámetros de filtro inválidos"),
            @ApiResponse(responseCode = "403", description = "No tienes permisos suficientes")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','SOCIO','NO_SOCIO')")
    @GetMapping("/listar/filtro")
    public ResponseEntity<List<?>> listarFiltro(
            @RequestParam(required = false) Boolean estado,
            @RequestParam(required = false) String nombre,
            @RequestParam(defaultValue = "0") int pagenumber,
            @RequestParam(defaultValue = "10") int pagesize
    ) {
        List<?> resultado = espacioService
                .listarEspaciosPorFiltros(estado, nombre, pagenumber, pagesize);
        return ResponseEntity.ok(resultado);
    }

    @Operation(
            summary = "Listar espacios activos para reservas",
            description = "Devuelve todos los espacios activos para el selector de reservas"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "403", description = "Sin permisos")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','SOCIO','NO_SOCIO')")
    @GetMapping("/listar/activos-reserva")
    public ResponseEntity<List<EspacioResponseDTO>> listarActivosParaReserva() {
        return ResponseEntity.ok(espacioService.listarEspaciosActivosParaReserva());
    }

    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @Operation(
            summary = "Actualizar Espacio",
            description = "El administrador  actualiza los  datos del espacio registrados en el sistema"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Espacio actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Actualizacion inválida")
    })
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<EspacioResponseDTO> actualizar(@PathVariable int id, @Valid @RequestBody EspacioUpdateRequestDTO dtoUpdate){
    return ResponseEntity.ok(espacioService.actualizarEspacio(id,dtoUpdate));
    }

    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @Operation(
            summary = "Eliminar Espacio",
            description = "El administrador  ingresa el id para eliminar un espacio registrado en el sistema"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Espacio eliminado correctamente"),
            @ApiResponse(responseCode = "400", description = "El ID del Espacio a eliminar es invalido.")
    })
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id){
       espacioService.eliminarEspacio(id);
       return ResponseEntity.noContent().build();
    }


    @Operation(
            summary = "Activar Espacio",
            description = "Pone en estado activo un espacio previamente dado de baja o recien creado."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Espacio activado correctamente"),
            @ApiResponse(responseCode = "400", description = "El espacio ya estaba activo o datos inválidos"),
            @ApiResponse(responseCode = "404", description = "No existe un espacio con ese ID")
    })

    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PutMapping("/activar/{id}")
    public ResponseEntity<EspacioResponseDTO> activar(
            @PathVariable int id) {
        EspacioResponseDTO updated = espacioService.activarEspacio(id);
        return ResponseEntity.ok(updated);
    }


    @ExceptionHandler(value = CampoNuloException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleCampoNuloExceptionException(CampoNuloException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = IdEspacioNoExistenteException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleIdEspacioNoExistenteException(IdEspacioNoExistenteException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = ActivarEspacioException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleActivarEspacio(ActivarEspacioException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = EspacioPreciosException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleEspacioPrecios(EspacioPreciosException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = EspacioReservadoException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleEspacioReservadoException(EspacioReservadoException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
}
