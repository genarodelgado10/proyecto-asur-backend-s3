package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.actividad.*;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.mapper.ActividadMapper;
import manosunidasuy.proyectoasurs3.model.*;
import manosunidasuy.proyectoasurs3.repository.*;
import manosunidasuy.proyectoasurs3.service.ActividadService;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ActividadServiceTest {

    @Mock private ActividadRepository actividadRepository;
    @Mock private ActividadMapper actividadMapper;
    @Mock private TipoActividadRepository tipoActividadRepository;
    @Mock private UsuarioRepository usuarioRepository;
    @Mock private EspacioRepository espacioRepository;

    @Mock private UsuarioHeader usuarioHeader;

    @InjectMocks
    private ActividadService actividadService;

    @Test
    void crearActividadConDatosValidos() {

        ActividadRequestDTO dto = new ActividadRequestDTO();
        dto.setNombre("Futbol");
        dto.setDescripcion("Partido");
        dto.setObjetivo("Divertirse");
        dto.setFec_actividad(LocalDate.now().plusDays(10));
        dto.setHoraActividad(LocalTime.of(18, 0));
        dto.setDuracion(2);
        dto.setInscripcion(true);
        dto.setFecha_apertura(LocalDate.now());
        dto.setCosto(100);
        dto.setTipo_pago(TipoCobro.EFECTIVO);
        dto.setObservaciones("Traer calzado adecuado");
        dto.setTipoActividad(1);
        dto.setEspacio(1);

        Usuario usuarioMock = Usuario.builder()
                .id(1L)
                .correo("admin@asur.org")
                .build();

        when(usuarioHeader.obtenerUsuarioHeader())
                .thenReturn(usuarioMock);

        Actividad actividad = new Actividad();
        ActividadResponseDTO response = new ActividadResponseDTO();

        when(actividadMapper.requestAActividad(dto))
                .thenReturn(actividad);
        when(actividadRepository.save(actividad))
                .thenReturn(actividad);
        when(actividadMapper.actividadADTO(actividad))
                .thenReturn(response);

        ActividadResponseDTO result = actividadService.crearActividad(dto);

        assertNotNull(result);
        verify(actividadRepository).save(actividad);
    }

    @Test
    void modificarActividadConfechaValida() {
        long id = 1L;

        ActividadRequestUpdate dto = new ActividadRequestUpdate();
        dto.setDescripcion("Desc nueva");
        dto.setObjetivo("Objetivo nuevo");
        dto.setFec_actividad(LocalDate.now().plusDays(1));
        dto.setFecha_apertura(LocalDate.now());
        dto.setHoraActividad(LocalTime.of(10, 0));
        dto.setDuracion(1);
        dto.setInscripcion(true);
        dto.setCosto(100);
        dto.setTipoActividad(1);
        dto.setEspacio(1);

        TipoActividad tipo = new TipoActividad();
        Actividad actividad = new Actividad();
        ActividadResponseUpdate response = new ActividadResponseUpdate();

        when(tipoActividadRepository.findById(1))
                .thenReturn(Optional.of(tipo));
        when(actividadRepository.findById(id))
                .thenReturn(Optional.of(actividad));
        when(actividadRepository.save(actividad))
                .thenReturn(actividad);
        when(actividadMapper.updateADTO(actividad))
                .thenReturn(response);

        ActividadResponseUpdate actualizado =
                actividadService.modificarActividad(id, dto);

        assertNotNull(actualizado);
        verify(actividadRepository).save(actividad);
    }

    @Test
    void eliminarActividadValida() {
        long id = 2L;
        Actividad actividad = new Actividad();
        actividad.setId(id);
        actividad.setEstado(true);

        when(actividadRepository.findById(id))
                .thenReturn(Optional.of(actividad));

        actividadService.eliminarActividad(id);

        assertFalse(actividad.getEstado());
        verify(actividadRepository).save(actividad);
    }

    @Test
    void eliminarActividadInexistente() {
        when(actividadRepository.findById(404L))
                .thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class,
                () -> actividadService.eliminarActividad(404L));
    }
}
