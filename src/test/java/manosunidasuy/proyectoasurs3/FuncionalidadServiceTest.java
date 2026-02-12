package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.model.Funcionalidad;
import manosunidasuy.proyectoasurs3.repository.FuncionalidadRepository;
import manosunidasuy.proyectoasurs3.service.FuncionalidadService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class FuncionalidadServiceTest {

    @Mock
    private FuncionalidadRepository funcionalidadRepository;

    @InjectMocks
    private FuncionalidadService funcionalidadService;

    @Test
    void crearFuncionalidadExitosamente() {
        FuncionalidadRequestDTO dto = new FuncionalidadRequestDTO();
        dto.setNombre("GESTION");
        dto.setDescripcion("Gestión administrativa");
        dto.setEstado(true);

        when(funcionalidadRepository.existsByNombre("GESTION")).thenReturn(false);
        when(funcionalidadRepository.save(any())).thenAnswer(invocation -> {
            Funcionalidad f = invocation.getArgument(0);
            f.setId(1);
            return f;
        });

        FuncionalidadResponseDTO resultado = funcionalidadService.crearFuncionalidad(dto);

        assertNotNull(resultado);
        assertEquals("GESTION", resultado.getNombre());
        verify(funcionalidadRepository).save(any());
    }

    @Test
    void crearFuncionalidadDuplicada() {
        FuncionalidadRequestDTO dto = new FuncionalidadRequestDTO();
        dto.setNombre("GESTION");
        dto.setDescripcion("Duplicado");
        dto.setEstado(true);

        when(funcionalidadRepository.existsByNombre("GESTION")).thenReturn(true);

        Exception ex = assertThrows(IllegalArgumentException.class, () ->
                funcionalidadService.crearFuncionalidad(dto));

        assertEquals("Ya existe una funcionalidad con ese nombre.", ex.getMessage());
        verify(funcionalidadRepository, never()).save(any());
    }

    @Test
    void modificarFuncionalidadCorrectamente() {
        Funcionalidad existente = Funcionalidad.builder()
                .id(1)
                .nombre("GESTION")
                .descripcion("Antigua")
                .estado(true)
                .build();

        FuncionalidadRequestDTO dto = new FuncionalidadRequestDTO();
        dto.setNombre("GESTION");
        dto.setDescripcion("Actualizada");
        dto.setEstado(false);

        when(funcionalidadRepository.findById(1)).thenReturn(Optional.of(existente));
        when(funcionalidadRepository.save(any())).thenReturn(existente);

        FuncionalidadResponseDTO result = funcionalidadService.modificarFuncionalidad(1, dto);

        assertEquals("GESTION", result.getNombre());
        assertEquals("Actualizada", result.getDescripcion());
        assertFalse(result.getEstado());

    }

    @Test
    void modificarFuncionalidadIntentoDeCambioDeNombre() {
        Funcionalidad existente = Funcionalidad.builder()
                .id(1)
                .nombre("GESTION")
                .descripcion("Original")
                .estado(true)
                .build();

        FuncionalidadRequestDTO dto = new FuncionalidadRequestDTO();
        dto.setNombre("OTRO");
        dto.setDescripcion("Desc");
        dto.setEstado(true);

        when(funcionalidadRepository.findById(1)).thenReturn(Optional.of(existente));

        Exception ex = assertThrows(IllegalArgumentException.class, () ->
                funcionalidadService.modificarFuncionalidad(1, dto));

        assertEquals("No se permite modificar el nombre de la funcionalidad.", ex.getMessage());
    }

    @Test
    void eliminarFuncionalidadCorrectamente() {
        Funcionalidad funcionalidad = Funcionalidad.builder()
                .id(1)
                .nombre("GESTION")
                .estado(true)
                .build();

        when(funcionalidadRepository.findById(1)).thenReturn(Optional.of(funcionalidad));

        funcionalidadService.eliminarFuncionalidad(1);

        verify(funcionalidadRepository).save(argThat(f -> f.getEstado().equals(false)));
    }

    @Test
    void eliminarFuncionalidadInexistente() {
        when(funcionalidadRepository.findById(999)).thenReturn(Optional.empty());

        Exception ex = assertThrows(NoSuchElementException.class, () ->
                funcionalidadService.eliminarFuncionalidad(999));

        assertEquals("Funcionalidad no encontrada con ID: 999", ex.getMessage());
    }

    @Test
    void ReactivarFuncionalidadCorrectamente() {
        Funcionalidad funcionalidad = Funcionalidad.builder()
                .id(1)
                .nombre("GESTION")
                .estado(false)
                .build();

        when(funcionalidadRepository.findById(1)).thenReturn(Optional.of(funcionalidad));

        funcionalidadService.reactivarFuncionalidad(1);

        verify(funcionalidadRepository).save(argThat(f -> f.getEstado().equals(true)));
    }

    @Test
    void reactivarFuncionalidadInexistente() {
        when(funcionalidadRepository.findById(99)).thenReturn(Optional.empty());

        Exception ex = assertThrows(NoSuchElementException.class, () ->
                funcionalidadService.reactivarFuncionalidad(99));

        assertEquals("Funcionalidad no encontrada con ID: 99", ex.getMessage());
    }

    @Test
    void listarFuncionalidadesPorEstado() {
        Funcionalidad f = Funcionalidad.builder().id(1).nombre("GESTION").estado(true).build();
        Pageable pageable = PageRequest.of(0, 10);
        Page<Funcionalidad> page = new PageImpl<>(List.of(f));

        when(funcionalidadRepository.findByEstado(true, pageable)).thenReturn(page);

        var result = funcionalidadService.listarFuncionalidadesPorEstado(true, pageable);

        assertEquals(1, result.size());
        assertEquals("GESTION", result.get(0).getNombre());
    }
}
