package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Null;
import manosunidasuy.proyectoasurs3.dto.actividad.ActividadResponseDTO;
import manosunidasuy.proyectoasurs3.dto.espacio.EspacioResponseDTO;
import manosunidasuy.proyectoasurs3.dto.inscripcionactividad.InsActividadResponseDTO;
import manosunidasuy.proyectoasurs3.dto.pago.PagoResponseDTO;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEspacioResponseDTO;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.exceptions.IdPerfilNoExistenteException;
import manosunidasuy.proyectoasurs3.model.AudUsuario;
import manosunidasuy.proyectoasurs3.model.ReservaEspacio;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.service.*;
import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@Tag(name = "17.-Reportes", description = "Obtener reportes del sistema")
@RequestMapping("/reportes")    @SecurityRequirement(name = "bearerAuth")
@PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
public class ReportesController {
    @Autowired
    private ReportesService reportesService;
    @Autowired
    private AuditoriaService auditoriaService;
    @Autowired
    private PagoService pagoService;
    @Autowired
    private ActividadService actividadService;
    @Autowired
    private EspacioService espacioService;
    @Autowired
    private ReservaEspacioService reservaEspacioService;
    @Autowired
    private InsActividadService insActividadService;

    @Operation(
            summary = "Generar Reporte de auditorias",
            description = "Permite descargar un reporte del sistema de auditorias en formato .xlsx"
    )
    @GetMapping("/auditorias/xlsx")
    public ResponseEntity<byte[]> exportarAuditorias(
            @RequestParam (required = false) Integer idUsuario,
            @RequestParam (required = false) String operacion,
            @RequestParam (required = false) LocalDate desde,
            @RequestParam (required = false) LocalDate hasta) throws Exception{
        List<AudUsuario> lista = auditoriaService.listarConFiltros(idUsuario, operacion, desde, hasta);
        byte[] xlsx = reportesService.crearReporte(lista);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        headers.setContentDisposition(ContentDisposition.attachment().filename("auditorias.xlsx").build());

        return new ResponseEntity<>(xlsx, headers, HttpStatus.OK);
    }
    @Operation(
            summary = "Generar Reporte de pagos",
            description = "Permite descargar un reporte del sistema de pagos en formato .xlsx"
    )
    @GetMapping("/pagos/xlsx")
    public ResponseEntity<byte[]> exportarPagos(@RequestParam(required = false) Long idUsuario,
                                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
                                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
                                                @RequestParam(required = false) TipoCobro formaCobro,
                                                @RequestParam(required = false) Boolean tieneActividad,
                                                @RequestParam(required = false) Boolean tieneReserva,
                                                @RequestParam(required = false) Boolean cuota,
                                                @RequestParam(defaultValue = "0") int pageNumber,
                                                @RequestParam(defaultValue = "10") int pageSize)  throws Exception {
        List<?> lista = pagoService.buscarPorFiltros(idUsuario, desde, hasta, formaCobro, tieneActividad, tieneReserva, cuota, pageNumber, pageSize);
        byte[] xlsx = reportesService.crearReporte(lista);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        headers.setContentDisposition(ContentDisposition.attachment().filename("pagos.xlsx").build());
        return new ResponseEntity<>(xlsx, headers, HttpStatus.OK);
    }

    @Operation(
            summary = "Generar Reporte de actividades",
            description = "Permite descargar un reporte del sistema de actividades en formato .xlsx"
    )
    @GetMapping("/actividad/xlsx")
    public ResponseEntity<byte[]> exportarActividades(@RequestParam(required = false) Boolean estado,
                                                      @RequestParam(required = false) Integer idTipoActividad,
                                                      @RequestParam(required = false) LocalDate fecha,
                                                      @RequestParam(required = false) Integer costo,
                                                      @RequestParam(required = false) String nomActividad,
                                                      @RequestParam(required = false) Boolean inscripcion,
                                                      @RequestParam(defaultValue = "0") int pageNumber,
                                                      @RequestParam(defaultValue = "10") int pageSize)throws Exception {
        List<?> lista = actividadService.listarActividades(nomActividad,idTipoActividad,fecha,costo,estado,inscripcion,pageNumber,pageSize);
        byte[] xlsx = reportesService.crearReporte(lista);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        headers.setContentDisposition(ContentDisposition.attachment().filename("actividades.xlsx").build());
        return new ResponseEntity<>(xlsx, headers, HttpStatus.OK);
    }
    @Operation(
            summary = "Generar Reporte de espacios",
            description = "Permite descargar un reporte del sistema de espacios en formato .xlsx"
    )
    @GetMapping("/espacios/xlsx")
    public ResponseEntity<byte[]> exportarEspacios(@RequestParam(required = false) Boolean estado,
                                                   @RequestParam(required = false) String nombre,
                                                   @RequestParam(defaultValue = "0") int pagenumber,
                                                   @RequestParam(defaultValue = "10") int pagesize) throws Exception{
        List<?> lista = espacioService.listarEspaciosPorFiltros(estado, nombre,pagenumber,pagesize);
        byte[] xlsx = reportesService.crearReporte(lista);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        headers.setContentDisposition(ContentDisposition.attachment().filename("espacios.xlsx").build());
        return new ResponseEntity<>(xlsx, headers, HttpStatus.OK);
    }
    @Operation(
            summary = "Generar Reporte de reservas",
            description = "Permite descargar un reporte del sistema de reservas en formato .xlsx"
    )

    @GetMapping("/reservas/xlsx")
    public ResponseEntity<byte[]> exportarReservas(
            @RequestParam(required = false) Boolean resCancelada,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaDesde,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaHasta,
            @RequestParam(required = false) List<Integer> espaciosIds) throws Exception {
        List<?> lista = reservaEspacioService.listarReservasPorFiltros(resCancelada, fechaDesde, fechaHasta, espaciosIds);
        byte[] xlsx = reportesService.crearReporte(lista);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        headers.setContentDisposition(ContentDisposition.attachment().filename("reservas_de_espacios.xlsx").build());
        return new ResponseEntity<>(xlsx, headers, HttpStatus.OK);
    }

    @Operation(
            summary = "Generar Reporte de Inscripciones",
            description = "Permite descargar un reporte del sistema de inscripciones en formato .xlsx"
    )
    @GetMapping("/inscripciones/xlsx")
    public ResponseEntity<byte[]> exportarInscripcionActividad(@RequestParam(required = false) LocalDate fechaInicio,
                                                               @RequestParam(required = false) LocalDate fechaFin,
                                                               @RequestParam(required = false) Boolean cancelacion,
                                                               @RequestParam(required = false) String nomActividades,
                                                               @RequestParam(required = false) String nomTipoActividad,
                                                               @RequestParam(defaultValue = "0") int page,
                                                               @RequestParam(defaultValue = "10") int size) throws Exception {
        List<InsActividadResponseDTO> lista = insActividadService.listarInscripciones(fechaInicio, fechaFin, cancelacion, nomActividades, nomTipoActividad, PageRequest.of(page, size));
        byte[] xlsx = reportesService.crearReporte(lista);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        headers.setContentDisposition(ContentDisposition.attachment().filename("inscripciones_a_actividades.xlsx").build());
        return new ResponseEntity<>(xlsx, headers, HttpStatus.OK);
    }

    @ExceptionHandler(value = NullPointerException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleNullPointerException(NullPointerException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
}
