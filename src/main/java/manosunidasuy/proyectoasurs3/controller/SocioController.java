package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import manosunidasuy.proyectoasurs3.dto.socio.SocioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.socio.SocioResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.*;
import manosunidasuy.proyectoasurs3.service.SocioService;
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
@RequestMapping("/socios")
@Tag(name = "04.Socios", description = "Gestionar socios")
public class SocioController {

    @Autowired
    private SocioService socioService;

    @Operation(
            summary = "Crear socio",
            description = "Permite ingresar la informacion restante de socio"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('SOCIO')")
    @PostMapping("/crear")
    public ResponseEntity<SocioResponseDTO> crearSocio(@RequestBody SocioRequestDTO socioDTO){
        return ResponseEntity.ok(socioService.crearSocio(socioDTO));
    }

    @Operation(
            summary = "Crear cualquier socio",
            description = "Permite registrar a cualquier socio introduciendo su id"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PostMapping("/crearDesdeAdmin")
    public ResponseEntity<SocioResponseDTO> crearSocioConAdmin(@RequestBody SocioRequestDTO socioRequestDTO,
                                                               @RequestParam Long idUsuario){
        return ResponseEntity.ok(socioService.crearSocioConAdmin(socioRequestDTO, idUsuario));
    }

    @Operation(
            summary = "Crear socio para usuario recién registrado",
            description = "Se usa en el registro público: crea el socio usando el id del usuario recién creado."
    )
    @PostMapping("/crearRegistro")
    public ResponseEntity<SocioResponseDTO> crearSocioRegistro(@RequestBody SocioRequestDTO socioRequestDTO,
                                                               @RequestParam Long idUsuario) {
        SocioResponseDTO socio = socioService.crearSocioConAdmin(socioRequestDTO, idUsuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(socio);
    }

    @Operation(
            summary = "Modificar socio",
            description = "Permite modificar la informacion del socio"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PutMapping("/modificar")
    public ResponseEntity<SocioResponseDTO> modificarSocio(@RequestBody SocioRequestDTO socioDTO,
                                                           @RequestParam Integer id){
        return ResponseEntity.ok(socioService.modificarSocio(id, socioDTO));
    }

    @Operation(
            summary = "Listar socios",
            description = "Permite listar la informacion de socio de los usuarios"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @GetMapping("/listar")
    public ResponseEntity<List<?>> listarSocios(@RequestParam (defaultValue = "0") int page,
                                                @RequestParam (defaultValue = "10") int size){
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(socioService.listarSocios(pageable));
    }

    @Operation(
            summary = "Obtener socio por ID",
            description = "Introduciendo un id, el sistema te muestra el socio asociado con el mismo"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @GetMapping("/obtener/{id}")
    public ResponseEntity<SocioResponseDTO> obtenerSocio(@PathVariable Integer id){
        return ResponseEntity.ok(socioService.obtenerSocioPorID(id));
    }

    @Operation(
            summary = "Eliminar socio",
            description = "Permite eliminar la informacion de un socio a travez de su id (baja logica)"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminarSocio(@PathVariable Integer id){
        socioService.eliminarSocio(id);
        return ResponseEntity.ok("Socio eliminado con exito");
    }

    @Operation(
            summary = "Obtener socio por ID de usuario",
            description = "Devuelve los datos de socio asociados al idUsuario"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @GetMapping("/obtenerPorUsuario")
    public ResponseEntity<SocioResponseDTO> obtenerSocioPorUsuario(@RequestParam Long idUsuario) {
        return ResponseEntity.ok(socioService.obtenerSocioPorUsuario(idUsuario));
    }

    @PutMapping("/actualizarNuevo")
    public ResponseEntity<SocioResponseDTO> actualizarNuevo(
            @RequestBody SocioRequestDTO socioDTO,
            @RequestParam Integer id){
        return ResponseEntity.ok(socioService.modificarSocioNuevo(id, socioDTO));
    }

    @Operation(
            summary = "Crear o actualizar socio desde admin",
            description = "Si el usuario ya tiene socio, lo actualiza; si no, lo crea."
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PutMapping("/crearOActualizarDesdeAdmin")
    public ResponseEntity<SocioResponseDTO> crearOActualizarDesdeAdmin(
            @RequestBody SocioRequestDTO socioRequestDTO,
            @RequestParam Long idUsuario) {
        return ResponseEntity.ok(
                socioService.crearOActualizarSocioDesdeAdmin(socioRequestDTO, idUsuario)
        );
    }



    @ExceptionHandler(UsuarioNoEsSocioException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleUsuarioNoEsSocio(UsuarioNoEsSocioException ex) {
        return new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
    }

    @ExceptionHandler(IdUsuarioNoExistenteException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleUsuarioNoExiste(IdUsuarioNoExistenteException ex) {
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }

    @ExceptionHandler(CorreoYaExistenteException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleCorreoYaExiste(CorreoYaExistenteException ex) {
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }

    @ExceptionHandler(DocumentoYaExistenteException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleDocumentoYaExiste(DocumentoYaExistenteException ex) {
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }

    @ExceptionHandler(DigitoVerificadorException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleDigitoIncorrecto(DigitoVerificadorException ex) {
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }

    @ExceptionHandler(SocioNoExisteException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleSocioNoExiste(SocioNoExisteException ex) {
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }

    @ExceptionHandler(SubcomisionNoExisteException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleSubcomisionNoExiste(SubcomisionNoExisteException ex) {
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleIllegalArgument(IllegalArgumentException ex) {
        return new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
    }

    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleValidationError(org.springframework.web.bind.MethodArgumentNotValidException ex) {
        String mensaje = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .reduce("", (m1, m2) -> m1 + m2 + "; ");
        return new ErrorResponse(HttpStatus.BAD_REQUEST.value(), mensaje.trim());
    }



}
