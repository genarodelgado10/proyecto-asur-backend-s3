package manosunidasuy.proyectoasurs3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import manosunidasuy.proyectoasurs3.dto.subcomision.SubcomisionRequest;
import manosunidasuy.proyectoasurs3.dto.subcomision.SubcomisionResponse;
import manosunidasuy.proyectoasurs3.service.SubcomisionesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "15.Subcomisiones", description = "Gestionar subcomisiones de socios")
@RequestMapping("/subcomisiones")
public class SubcomisionesController {
    @Autowired
    private SubcomisionesService subcomisionesService;

    @Operation(
            summary = "Crear una subcomision",
            description = "Ingresa un nombre y una descripcion para crear una subcomision"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','SOCIO')")
    @PostMapping("/crear")
    public SubcomisionResponse crearSubcomision(@RequestBody SubcomisionRequest subcomisionRequest){
        return subcomisionesService.crearSubcomision(subcomisionRequest);
    }

    @Operation(
            summary = "Listado de subcomisiones",
            description = "Ingresa una pagina y el tamaño para listar las subcomisiones"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO')")
    @GetMapping("/listar")
    public List<?> listarSubcomisiones(@RequestParam (defaultValue = "0") int page, @RequestParam (defaultValue = "10") int size){
        Pageable pageable = PageRequest.of(page, size);
        return subcomisionesService.listarSubcomisiones(pageable);
    }

    @Operation(
            summary = "Eliminar una subcomision",
            description = "Al ingresar un id de una subcomision, el sistema la elimina"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','AUXILIAR_ADMINISTRATIVO','SOCIO')")
    @DeleteMapping("/eliminar")
    public String eliminarSubcomision(@RequestParam int id){
        subcomisionesService.eliminarSubcomision(id);
        return "Subcomision con id: " + id + " eliminada";
    }
}
