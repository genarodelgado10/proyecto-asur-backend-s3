package manosunidasuy.proyectoasurs3;


import manosunidasuy.proyectoasurs3.dto.tipoActividad.TipoActividadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.tipoActividad.TipoActividadRequestDelete;
import manosunidasuy.proyectoasurs3.dto.tipoActividad.TipoActividadResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.IdTipoActNoExistenteException;
import manosunidasuy.proyectoasurs3.mapper.TipoActividadMapper;
import manosunidasuy.proyectoasurs3.model.TipoActividad;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.TipoActividadRepository;
import manosunidasuy.proyectoasurs3.service.TipoActividadService;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;




import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class TipoActividadServiceTest {


    @Mock
    private TipoActividadRepository tipoActividadRepository;
    @Mock
    private UsuarioHeader usuarioHeader;



    @Mock
    private TipoActividadMapper tipoActividadMapper;


    @InjectMocks
    private TipoActividadService tipoActividadService;


    @Test
    void crearConDatosValidos() {
        TipoActividadRequestDTO request = new TipoActividadRequestDTO();
        request.setTipo_act_nombre("Taller");
        request.setTipo_act_descripcion("Capacitación práctica");


        TipoActividad entidad = new TipoActividad();
        entidad.setNombre("Taller");
        entidad.setDescripcion("Capacitación práctica");
        entidad.setEstado(false);


        TipoActividadResponseDTO response = new TipoActividadResponseDTO();
        response.setTipo_act_nombre("Taller");
        response.setTipo_act_descripcion("Capacitación práctica");
        response.setEstado(false);


        when(tipoActividadMapper.requestToTipoAct(request)).thenReturn(entidad);
        when(tipoActividadRepository.save(entidad)).thenReturn(entidad);
        when(tipoActividadMapper.tipoActToPerfil(entidad)).thenReturn(response);


        TipoActividadResponseDTO result = tipoActividadService.crearTipoActividad(request);


        assertEquals("Taller", result.getTipo_act_nombre());
        assertFalse(result.getEstado());
        verify(tipoActividadRepository).save(entidad);
    }


    @Test
    void listarSinEstado() {
        Pageable pageable = PageRequest.of(0, 10);

        TipoActividad tipo = new TipoActividad();
        tipo.setNombre("Charla");
        tipo.setDescripcion("Actividad informativa");

        TipoActividadResponseDTO dto = new TipoActividadResponseDTO();
        dto.setTipo_act_nombre("Charla");
        dto.setTipo_act_descripcion("Actividad informativa");

        Page<TipoActividad> page = new PageImpl<>(List.of(tipo));


        Usuario usuario = new Usuario();
        usuario.setTipoUsuario(TipoUsuario.SOCIO);


        when(usuarioHeader.obtenerUsuarioHeader()).thenReturn(usuario);

        when(tipoActividadRepository.findAll(pageable)).thenReturn(page);
        when(tipoActividadMapper.tipoActToPerfil(tipo)).thenReturn(dto);

        List<?> resultados = tipoActividadService.listarTipoActividades(null, pageable);

        assertEquals(1, resultados.size());
        assertEquals(dto, resultados.get(0));
    }

    @Test
    void actualizarConIdValido() {
        int id = 1;
        TipoActividadRequestDTO request = new TipoActividadRequestDTO();
        request.setTipo_act_nombre("Seminario");
        request.setTipo_act_descripcion("Sesión académica");


        TipoActividad tipo = new TipoActividad();
        tipo.setId(id);
        tipo.setNombre("Viejo");
        tipo.setDescripcion("Desc");


        TipoActividadResponseDTO dto = new TipoActividadResponseDTO();
        dto.setTipo_act_nombre("Seminario");
        dto.setTipo_act_descripcion("Sesión académica");


        when(tipoActividadRepository.findById(id)).thenReturn(Optional.of(tipo));
        when(tipoActividadRepository.save(tipo)).thenReturn(tipo);
        when(tipoActividadMapper.tipoActToPerfil(tipo)).thenReturn(dto);


        TipoActividadResponseDTO actualizado = tipoActividadService.actualizarTipoActividad(id, request);


        assertEquals("Seminario", actualizado.getTipo_act_nombre());
        verify(tipoActividadRepository).save(tipo);
    }


    @Test
    void actualizarConIdInvalido() {
        TipoActividadRequestDTO request = new TipoActividadRequestDTO();
        request.setTipo_act_nombre("Taller");
        request.setTipo_act_descripcion("Desc");


        when(tipoActividadRepository.findById(99)).thenReturn(Optional.empty());


        assertThrows(IdTipoActNoExistenteException.class, () ->
                tipoActividadService.actualizarTipoActividad(99, request));
    }


    @Test
    void eliminarConIdValidoYActivo() {
        int id = 2;
        TipoActividad tipo = new TipoActividad();
        tipo.setId(id);
        tipo.setEstado(true);


        TipoActividadRequestDelete dto = new TipoActividadRequestDelete();
        dto.setFec_baja(LocalDate.now());
        dto.setRaz_baja("Finalizó el ciclo");
        dto.setComentario("No se realizará más");


        when(tipoActividadRepository.findById(id)).thenReturn(Optional.of(tipo));


        tipoActividadService.eliminarTipoActividad(id, dto);


        assertFalse(tipo.getEstado());
        assertEquals("Finalizó el ciclo", tipo.getRazonBaja());
        verify(tipoActividadRepository).save(tipo);
    }


    @Test
    void eliminarConIdInvalidoYlanzaExcepcion() {
        when(tipoActividadRepository.findById(404)).thenReturn(Optional.empty());


        TipoActividadRequestDelete dto = new TipoActividadRequestDelete();
        dto.setFec_baja(LocalDate.now());
        dto.setRaz_baja("Error");
        dto.setComentario("Inexistente");


        assertThrows(IdTipoActNoExistenteException.class, () ->
                tipoActividadService.eliminarTipoActividad(404, dto));
    }


    @Test
    void eliminarYaInactivoYlanzaExcepcion() {
        int id = 3;
        TipoActividad tipo = new TipoActividad();
        tipo.setId(id);
        tipo.setEstado(false);


        when(tipoActividadRepository.findById(id)).thenReturn(Optional.of(tipo));


        TipoActividadRequestDelete dto = new TipoActividadRequestDelete();
        dto.setFec_baja(LocalDate.now());
        dto.setRaz_baja("No aplica");
        dto.setComentario("Ya está inactivo");


        assertThrows(IllegalStateException.class, () ->
                tipoActividadService.eliminarTipoActividad(id, dto));
    }
}
