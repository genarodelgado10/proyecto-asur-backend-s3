package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import manosunidasuy.proyectoasurs3.dto.pago.*;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.exceptions.EntidadNoEncontradaException;
import manosunidasuy.proyectoasurs3.exceptions.PagoInvalidoException;
import manosunidasuy.proyectoasurs3.service.PagoService;
import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/pagos")
@Tag(name = "13.Pagos", description = "Gestionar pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @PostMapping("/cuota")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @Operation(summary = "Registrar un nuevo pago de cuota")
    public ResponseEntity<PagoCuotaResponseDTO> crearPagoCuota(@Valid @RequestBody PagoCuotaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pagoService.crearPagoCuota(dto));
    }

    @PostMapping("/actividad-reserva")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @Operation(summary = "Registrar un nuevo pago por actividad o reserva")
    public ResponseEntity<PagoActividadReservaResponseDTO> crearPagoActividadReserva(@Valid @RequestBody PagoActividadReservaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pagoService.crearPagoActividadOReserva(dto));
    }

    @PutMapping("/cuota/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @Operation(summary = "Modificar un pago de cuota")
    public ResponseEntity<PagoCuotaResponseDTO> modificarPagoCuota(@PathVariable Long id,
                                                                   @Valid @RequestBody PagoCuotaRequestDTO dto) {
        return ResponseEntity.ok(pagoService.modificarPagoCuota(id, dto));
    }

    @PutMapping("/actividad-reserva/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @Operation(summary = "Modificar un pago por actividad o reserva")
    public ResponseEntity<PagoActividadReservaResponseDTO> modificarPagoActividadReserva(@PathVariable Long id,
                                                                                         @Valid @RequestBody PagoActividadReservaRequestDTO dto) {
        return ResponseEntity.ok(pagoService.modificarPagoActividadOReserva(id, dto));
    }

    @DeleteMapping("/eliminar/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @Operation(summary = "Eliminar un pago")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pagoService.eliminarPago(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/listar-filtros")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @Operation(summary = "Filtrar pagos por múltiples criterios")
    public ResponseEntity<List<?>> filtrarPagos(
            @RequestParam(required = false) Long idUsuario,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            @RequestParam(required = false) TipoCobro formaCobro,
            @RequestParam(required = false) Boolean tieneActividad,
            @RequestParam(required = false) Boolean tieneReserva,
            @RequestParam(required = false) Boolean cuota,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(pagoService.buscarPorFiltros(idUsuario, desde, hasta, formaCobro,
                tieneActividad, tieneReserva, cuota, pageNumber, pageSize));
    }

    @ExceptionHandler(PagoInvalidoException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handlePagoInvalidoException(PagoInvalidoException ex) {
        return new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
    }

    @ExceptionHandler(EntidadNoEncontradaException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleEntidadNoEncontradaException(EntidadNoEncontradaException ex) {
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
}
