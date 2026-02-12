package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEspacioAbonoRequest;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEspacioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEspacioResponseDTO;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEstadoResponse;
import manosunidasuy.proyectoasurs3.exceptions.*;
import manosunidasuy.proyectoasurs3.service.ReservaEspacioService;
import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@Tag(name = "12.Reserva de Espacios", description = "Gestionar reservas de espacios")
@RequestMapping("/reservaespacios")
public class ReservaEspacioController {

    @Autowired
    private ReservaEspacioService reservaEspacioService;


@Operation(
        summary = "Crear Reserva de Espacio",
        description = "Registra una reserva del espacio en el sistema"
)
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Reserva de Espacio creada exitosamente"),
            @ApiResponse(responseCode = "400" , description = "Datos inválidos")
    })


@SecurityRequirement(name = "bearerAuth")
@PreAuthorize("hasAnyRole('ADMIN', 'AUXILIAR_ADMINISTRATIVO', 'SOCIO', 'NO_SOCIO')")
@PostMapping("/crear")
public ResponseEntity<ReservaEspacioResponseDTO> crear(@RequestBody ReservaEspacioRequestDTO dto){
    return ResponseEntity.ok(reservaEspacioService.crearReserva(dto));
}


    @Operation(
            summary     = "Abonar reserva existente",
            description = "Permite a ADMIN o AUXILIAR_ADMINISTRATIVO agregar un pago a una reserva"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Abono aplicado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o abono excede saldo pendiente"),
            @ApiResponse(responseCode = "403", description = "Sin permisos")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PatchMapping("/abonar/{id}")
    public ResponseEntity<ReservaEspacioResponseDTO> abonar(
            @PathVariable("id") Long idReserva,
            @RequestBody @Valid ReservaEspacioAbonoRequest body
    ) {
        return ResponseEntity.ok(
                reservaEspacioService.abonarReserva(idReserva, body.getImp_pagado())
        );
    }



    @Operation(
            summary = "Cancelar una reserva de espacio",
            description = "Cambia el estado de la reserva a cancelada"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Reserva cancelada exitosamente"),
            @ApiResponse(responseCode = "400", description = "ID inválido o reserva no encontrada")
    })


    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN', 'AUXILIAR_ADMINISTRATIVO', 'SOCIO', 'NO_SOCIO')")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
      reservaEspacioService.cancelarReserva(id);
      return ResponseEntity.noContent().build();
    }


    @Operation(
            summary = "Listar reservas/cancelaciones por filtros",
            description = "Listar por rango de fechas/cancelacion/confirmacion/espacios"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado filtrado exitoso"),
            @ApiResponse(responseCode = "400", description = "Parámetros de filtro inválidos"),
            @ApiResponse(responseCode = "403", description = "Sin permisos")
    })

    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','SOCIO','NO_SOCIO')")    @GetMapping("/listar/filtro")
    public ResponseEntity<List<?>> listarFiltro(
            @RequestParam(required = false) Boolean resCancelada,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaDesde,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaHasta,
            @RequestParam(required = false) List<Integer> espaciosIds
    ) {
        List<?> resultado = reservaEspacioService
                .listarReservasPorFiltros(resCancelada, fechaDesde, fechaHasta, espaciosIds);
        return ResponseEntity.ok(resultado);
    }


    @Operation(
            summary = "Activacion de Reserva",
            description = "Permite reactivar una reserva cancelada"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PatchMapping("/activar/{id}")
    public ResponseEntity<ReservaEstadoResponse> actualizarEstado(@PathVariable Long id){
        return ResponseEntity.ok(reservaEspacioService.modificarReserva(id));
    }

    @ExceptionHandler(value = ReservaExistenteException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleReservaExistenteException(ReservaExistenteException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = ReservaFechaException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleReservaFechaException(ReservaFechaException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = ReservaImporteException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleReservaImporteExceptionException(ReservaImporteException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = ReservaNoActivaException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleReservaNoActivaException(ReservaNoActivaException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = ReservaNoEncontradaException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleReservaNoEncontradaException(ReservaNoEncontradaException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = EspacioNoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleEspacioNoEncontradoException(EspacioNoEncontradoException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
}

