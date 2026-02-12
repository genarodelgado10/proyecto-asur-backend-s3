package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.inscripcionactividad.InsActividadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.inscripcionactividad.InsActividadResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.FechaInscripcionException;
import manosunidasuy.proyectoasurs3.exceptions.InscripcionException;
import manosunidasuy.proyectoasurs3.exceptions.UsuarioInscriptoException;
import manosunidasuy.proyectoasurs3.mapper.InsActividadMapper;
import manosunidasuy.proyectoasurs3.model.*;
import manosunidasuy.proyectoasurs3.repository.*;
import manosunidasuy.proyectoasurs3.service.InsActividadService;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class InsActividadServiceTest {

    @Mock private InsActividadRepository insActividadRepository;
    @Mock private ActividadRepository actividadRepository;
    @Mock private UsuarioRepository usuarioRepository;
    @Mock private InsActividadMapper insActividadMapper;
    @Mock private UsuarioHeader usuarioHeader;

    @InjectMocks
    private InsActividadService insActividadService;

    private Usuario usuario;

    @BeforeEach
    void setupUsuario() {
        usuario = Usuario.builder()
                .id(1L)
                .correo("usuario@correo.com")
                .build();

        when(usuarioHeader.obtenerUsuarioHeader())
                .thenReturn(usuario);
    }

    @Test
    void crearInscripcionExitosa() {

        InsActividadRequestDTO dto = new InsActividadRequestDTO();
        dto.setIdActividad(1L);

        Actividad actividad = new Actividad();
        actividad.setEstado(true);
        actividad.setInscripcion(true);
        actividad.setUsuario(usuario);
        actividad.setFechaActividad(LocalDate.now().plusDays(1));
        actividad.setFechaInscripcion(LocalDate.now().minusDays(1));
        actividad.setHoraActividad(LocalTime.of(10, 0));
        actividad.setDuracion(60);

        InscripcionActividad inscripcion = InscripcionActividad.builder()
                .id(new InscripcionActividad.usuarioActividadIdPK(usuario.getId(), 1L))
                .actividad(actividad)
                .usuario(usuario)
                .fechaInscripcion(Timestamp.valueOf(LocalDateTime.now()))
                .insCancelada(false)
                .build();

        when(actividadRepository.findById(1L)).thenReturn(Optional.of(actividad));
        when(insActividadRepository.findByUsuarioIdAndActividad_FechaActividad(
                eq(usuario.getId()), any(LocalDate.class)))
                .thenReturn(Collections.emptyList());
        when(insActividadMapper.requestAInscripcionActividad(dto, usuario.getId(), actividad))
                .thenReturn(inscripcion);
        when(insActividadRepository.save(any())).thenReturn(inscripcion);

        InsActividadResponseDTO responseDto = new InsActividadResponseDTO();
        responseDto.setIdUsuario(usuario.getId());
        responseDto.setIdActividad(1L);
        responseDto.setInsCancelada(false);

        when(insActividadMapper.inscripcionADTO(any())).thenReturn(responseDto);

        InsActividadResponseDTO res = insActividadService.crearInscripcion(dto);

        assertNotNull(res);
        assertEquals(usuario.getId(), res.getIdUsuario());
        assertEquals(1L, res.getIdActividad());
    }


    @Test
    void crearInscripcionActividadPasada() {

        InsActividadRequestDTO dto = new InsActividadRequestDTO();
        dto.setIdActividad(1L);

        Actividad actividad = new Actividad();
        actividad.setEstado(true);
        actividad.setInscripcion(true);
        actividad.setUsuario(usuario);
        actividad.setFechaActividad(LocalDate.now().minusDays(1));

        when(actividadRepository.findById(1L)).thenReturn(Optional.of(actividad));

        FechaInscripcionException ex = assertThrows(
                FechaInscripcionException.class,
                () -> insActividadService.crearInscripcion(dto)
        );

        assertEquals("No se puede inscribir a una actividad que ya ocurrió.", ex.getMessage());
    }

    @Test
    void crearInscripcionActividadInactiva() {

        InsActividadRequestDTO dto = new InsActividadRequestDTO();
        dto.setIdActividad(1L);

        Actividad actividad = new Actividad();
        actividad.setEstado(false);
        actividad.setInscripcion(true);
        actividad.setUsuario(usuario);
        actividad.setFechaActividad(LocalDate.now().plusDays(1));
        actividad.setFechaInscripcion(LocalDate.now().minusDays(1));
        actividad.setDuracion(60);
        actividad.setHoraActividad(LocalTime.of(10, 0));

        when(actividadRepository.findById(1L)).thenReturn(Optional.of(actividad));
        when(insActividadRepository.findByUsuarioIdAndActividad_FechaActividad(
                eq(usuario.getId()), any(LocalDate.class)))
                .thenReturn(Collections.emptyList());

        InscripcionException ex = assertThrows(
                InscripcionException.class,
                () -> insActividadService.crearInscripcion(dto)
        );

        assertEquals("La actividad no está activa para inscripciones.", ex.getMessage());
    }

    @Test
    void crearInscripcionInscripcionDuplicada() {

        InsActividadRequestDTO dto = new InsActividadRequestDTO();
        dto.setIdActividad(1L);

        Actividad actividad = new Actividad();
        actividad.setEstado(true);
        actividad.setInscripcion(true);
        actividad.setUsuario(usuario);
        actividad.setFechaActividad(LocalDate.now().plusDays(1));
        actividad.setFechaInscripcion(LocalDate.now().minusDays(1));
        actividad.setDuracion(60);
        actividad.setHoraActividad(LocalTime.of(10, 0));

        when(actividadRepository.findById(1L)).thenReturn(Optional.of(actividad));
        when(insActividadRepository.existsById_IdUsuarioAndId_IdActividad(1L, 1L))
                .thenReturn(true);

        UsuarioInscriptoException ex = assertThrows(
                UsuarioInscriptoException.class,
                () -> insActividadService.crearInscripcion(dto)
        );

        assertEquals("El usuario ya está inscripto en esta actividad.", ex.getMessage());
    }

    @Test
    void crearInscripcionActividadSinInscripcion() {

        InsActividadRequestDTO dto = new InsActividadRequestDTO();
        dto.setIdActividad(1L);

        Actividad actividad = new Actividad();
        actividad.setEstado(true);
        actividad.setInscripcion(false);
        actividad.setUsuario(usuario);
        actividad.setFechaActividad(LocalDate.now().plusDays(1));
        actividad.setFechaInscripcion(LocalDate.now().minusDays(1));
        actividad.setDuracion(60);
        actividad.setHoraActividad(LocalTime.of(10, 0));

        when(actividadRepository.findById(1L)).thenReturn(Optional.of(actividad));
        when(insActividadRepository.findByUsuarioIdAndActividad_FechaActividad(
                eq(usuario.getId()), any(LocalDate.class)))
                .thenReturn(Collections.emptyList());

        InscripcionException ex = assertThrows(
                InscripcionException.class,
                () -> insActividadService.crearInscripcion(dto)
        );

        assertEquals("Esta actividad no requiere inscripción.", ex.getMessage());
    }

    @Test
    void crearInscripcionInscripcionAntesDelInicio() {

        InsActividadRequestDTO dto = new InsActividadRequestDTO();
        dto.setIdActividad(1L);

        Actividad actividad = new Actividad();
        actividad.setEstado(true);
        actividad.setInscripcion(true);
        actividad.setUsuario(usuario);
        actividad.setFechaInscripcion(LocalDate.now().plusDays(2));
        actividad.setFechaActividad(LocalDate.now().plusDays(5));
        actividad.setDuracion(60);
        actividad.setHoraActividad(LocalTime.of(10, 0));

        when(actividadRepository.findById(1L)).thenReturn(Optional.of(actividad));
        when(insActividadRepository.findByUsuarioIdAndActividad_FechaActividad(
                eq(usuario.getId()), any(LocalDate.class)))
                .thenReturn(Collections.emptyList());

        FechaInscripcionException ex = assertThrows(
                FechaInscripcionException.class,
                () -> insActividadService.crearInscripcion(dto)
        );

        assertEquals("La inscripción aún no ha comenzado para esta actividad.", ex.getMessage());
    }

}
