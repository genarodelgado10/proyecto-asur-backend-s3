package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import manosunidasuy.proyectoasurs3.dto.usuario.*;
import manosunidasuy.proyectoasurs3.dto.usuario.admin.UsuarioModificarAdminRq;
import manosunidasuy.proyectoasurs3.dto.usuario.admin.UsuarioResponseAdmin;
import manosunidasuy.proyectoasurs3.exceptions.*;
import manosunidasuy.proyectoasurs3.mapper.UsuarioMapper;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.service.UsuarioService;
import manosunidasuy.proyectoasurs3.utils.ErrorResponse;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@Tag(name = "03.Usuarios", description = "Gestionar usuarios del sistema")
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioMapper usuarioMapper;

    @Autowired
    private UsuarioHeader usuarioHeader;


    @Operation(
            summary = "Crear usuario",
            description = "Registra un nuevo usuario en el sistema"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuario creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping("/crear")
    public ResponseEntity<UsuarioResponseDTO> crear(@RequestBody UsuarioRequestDTO dto) throws IllegalAccessException {
        return ResponseEntity.ok(usuarioService.createUsuario(dto));
    }

    @Operation(
            summary = "Listar usuarios",
            description = "Lista todos los usuarios registrados en el sistema. Si se pasa el parámetro estado, filtra por estado."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "403", description = "No tienes permisos suficientes"),
            @ApiResponse(responseCode = "200", description = "Usuarios listados correctamente"),
            @ApiResponse(responseCode = "400", description = "Listado inválido")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @GetMapping("/listar")
    public ResponseEntity<List<?>> listarPage(@RequestParam(required = false) Boolean estado,
                                               @RequestParam(defaultValue = "0") int page,
                                               @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(usuarioService.listarUsuariosPaginados(estado, pageable));

    }

    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @Operation(
            summary = "Actualizar Usuario",
            description = "El usuario actualiza sus datos registrados en el sistema"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Actualizacion inválida")
    })
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<UsuarioResponseAdmin> actualizar(@PathVariable Long id, @RequestBody UsuarioModificarAdminRq dto){
        return ResponseEntity.ok(usuarioService.updateUsuario(id,dto));

    }

    @Operation(
            summary = "Eliminar Usuario",
            description = "El usuario ingresa el id para eliminar un usuario registrado en el sistema"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Usuario eliminado correctamente."),
            @ApiResponse(responseCode = "400", description = "El ID del Usuario a eliminar es invalido.")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
         usuarioService.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }


    @Operation(
            summary = "Activar Usuario",
            description = "Permite activar un usuario ingresando su id"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @PatchMapping("/activar/{id}")
    public ResponseEntity<UsuarioEstadoResponse> modificarEstado(@PathVariable Long id){
        return ResponseEntity.ok(usuarioService.actualizarEstado(id));
    }
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @GetMapping("/obtener/{id}")
    public ResponseEntity<UsuarioResponseDTO> getUsuarioPorID(@PathVariable Long id){
        return ResponseEntity.ok(usuarioService.obtenerPorID(id));
    }

    @GetMapping("/me")
    public ResponseEntity<UsuarioResponseDTO> getDatosPropios() {
        Usuario usuario = usuarioHeader.obtenerUsuarioHeader();
        UsuarioResponseDTO dto = usuarioMapper.usuarioADTO(usuario);
        return ResponseEntity.ok(dto);
    }


    @Operation(
            summary = "Actualizar Datos Propios",
            description = "Permite al usuario (SOCIO/NO_SOCIO) modificar sólo sus datos personales."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Actualización inválida"),
            @ApiResponse(responseCode = "401", description = "No autorizado"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('SOCIO','NO_SOCIO')")
    @PutMapping("/me")
    public ResponseEntity<UsuarioModificarResponse> modificarDatosPropios(
            @RequestBody @Valid UsuarioModificarRequest dto
    ) {
        UsuarioModificarResponse respuesta = usuarioService.modificarDatosPropios(dto);
        return ResponseEntity.ok(respuesta);
    }


    @ExceptionHandler(value = CorreoYaExistenteException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleCorreoYaExistenteException(CorreoYaExistenteException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = DigitoVerificadorException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleDigitoVerificadorException(DigitoVerificadorException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = DocumentoYaExistenteException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleDocumentoYaExistenteException(DocumentoYaExistenteException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = AutorizacionException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorResponse handleAutorizacionException(AutorizacionException ex){
        return new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), ex.getMessage());
    }
    @ExceptionHandler(value = IdUsuarioNoExistenteException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleIdUsuarioNoExistenteException(IdUsuarioNoExistenteException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }
    @ExceptionHandler(value = CampoNuloException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleCampoNuloExceptionException(CampoNuloException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
    @ExceptionHandler(value = FormatoPasswordException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleFormatoPasswordException(FormatoPasswordException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }
}

