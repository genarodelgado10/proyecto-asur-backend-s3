package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.accesoFuncionalidad.AccesoFuncionalidadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.accesoFuncionalidad.AccesoFuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.IdFuncionalidadNoExistenteException;
import manosunidasuy.proyectoasurs3.exceptions.IdPerfilNoExistenteException;
import manosunidasuy.proyectoasurs3.mapper.AccesoFuncionalidadMapper;
import manosunidasuy.proyectoasurs3.mapper.FuncionalidadMapper;
import manosunidasuy.proyectoasurs3.mapper.PerfilMapper;
import manosunidasuy.proyectoasurs3.model.AccesoFuncionalidad;
import manosunidasuy.proyectoasurs3.model.Funcionalidad;
import manosunidasuy.proyectoasurs3.model.Perfil;
import manosunidasuy.proyectoasurs3.repository.AccesoFuncionalidadRepository;
import manosunidasuy.proyectoasurs3.repository.FuncionalidadRepository;
import manosunidasuy.proyectoasurs3.repository.PerfilRepository;
import manosunidasuy.proyectoasurs3.service.AccesoFuncionalidadService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class AccesoFuncionalidadServiceTest {

    @Mock
    private AccesoFuncionalidadRepository accesoFuncionalidadRepository;
    @Mock
    private PerfilRepository perfilRepository;
    @Mock
    private FuncionalidadRepository funcionalidadRepository;
    @Mock
    private AccesoFuncionalidadMapper accesoFuncionalidadMapper;
    @Mock
    private PerfilMapper perfilMapper;
    @Mock
    private FuncionalidadMapper funcionalidadMapper;

    @InjectMocks
    private AccesoFuncionalidadService accesoFuncionalidadService;

    private AccesoFuncionalidadRequestDTO requestDTO;
    private Perfil perfil;
    private Funcionalidad funcionalidad;
    private AccesoFuncionalidad acceso;
    private PerfilResponseDTO perfilResponse;
    private FuncionalidadResponseDTO funcionalidadResponse;

    @BeforeEach
    void setUp() {
        requestDTO = new AccesoFuncionalidadRequestDTO();
        requestDTO.setIdPerfil(1);
        requestDTO.setIdFuncionalidad(2);

        perfil = Perfil.builder()
                .id(1)
                .nombre("Admin")
                .descripcion("Administrador")
                .estado(true)
                .build();

        funcionalidad = Funcionalidad.builder()
                .id(2)
                .nombre("GESTION")
                .descripcion("Gestión del sistema")
                .estado(true)
                .build();

        acceso = AccesoFuncionalidad.builder()
                .id(new AccesoFuncionalidad.AccesoFuncionalidadId(1, 2))
                .perfil(perfil)
                .funcionalidad(funcionalidad)
                .build();

        perfilResponse = new PerfilResponseDTO();
        perfilResponse.setNom_perfil("Admin");
        perfilResponse.setDes_perfil("Administrador");
        perfilResponse.setEstado(true);

        funcionalidadResponse = new FuncionalidadResponseDTO();
        funcionalidadResponse.setId(2);
        funcionalidadResponse.setNombre("GESTION");
        funcionalidadResponse.setDescripcion("Gestión del sistema");
        funcionalidadResponse.setEstado(true);
    }

    @Test
    void testCrearAccesoExitoso() {

        when(perfilRepository.findById(anyInt()))
                .thenReturn(Optional.of(perfil));
        when(funcionalidadRepository.findById(anyInt()))
                .thenReturn(Optional.of(funcionalidad));
        when(accesoFuncionalidadRepository.existsById(any()))
                .thenReturn(false);
        when(accesoFuncionalidadRepository.save(any(AccesoFuncionalidad.class)))
                .thenReturn(acceso);


        AccesoFuncionalidadResponseDTO expectedResponse =
                new AccesoFuncionalidadResponseDTO(
                        perfilResponse,
                        FuncionalidadMapper.toDTO(funcionalidad)
                );


        when(accesoFuncionalidadMapper.toResponseDTO(any(AccesoFuncionalidad.class)))
                .thenReturn(expectedResponse);


        AccesoFuncionalidadResponseDTO response =
                accesoFuncionalidadService.crearAcceso(requestDTO);


        assertNotNull(response);
        assertEquals("Admin", response.getPerfil().getNom_perfil());
        assertEquals("GESTION", response.getFuncionalidad().getNombre());

        verify(accesoFuncionalidadRepository, times(1))
                .save(any(AccesoFuncionalidad.class));
    }


    @Test
    void testCrearAccesoConPerfilInexistente() {
        when(perfilRepository.findById(1)).thenReturn(Optional.empty());
        assertThrows(IdPerfilNoExistenteException.class,
                () -> accesoFuncionalidadService.crearAcceso(requestDTO));
    }

    @Test
    void testCrearAccesoConFuncionalidadInexistente() {
        when(perfilRepository.findById(1)).thenReturn(Optional.of(perfil));
        when(funcionalidadRepository.findById(2)).thenReturn(Optional.empty());
        assertThrows(IdFuncionalidadNoExistenteException.class,
                () -> accesoFuncionalidadService.crearAcceso(requestDTO));
    }

    @Test
    void testEliminarAcceso() {
        AccesoFuncionalidad.AccesoFuncionalidadId id =
                new AccesoFuncionalidad.AccesoFuncionalidadId(1, 2);
        when(accesoFuncionalidadRepository.existsById(id)).thenReturn(true);
        doNothing().when(accesoFuncionalidadRepository).deleteById(id);

        accesoFuncionalidadService.eliminarAcceso(1, 2);

        verify(accesoFuncionalidadRepository).deleteById(id);
    }

    @Test
    void testEliminarAccesoInexistente() {
        AccesoFuncionalidad.AccesoFuncionalidadId id =
                new AccesoFuncionalidad.AccesoFuncionalidadId(1, 2);
        when(accesoFuncionalidadRepository.existsById(id)).thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> accesoFuncionalidadService.eliminarAcceso(1, 2));
    }

    @Test
    void testListarTodosVacio() {
        when(accesoFuncionalidadRepository.findAll())
                .thenReturn(Collections.emptyList());
        List<AccesoFuncionalidadResponseDTO> lista =
                accesoFuncionalidadService.listarTodos();
        assertTrue(lista.isEmpty());
    }
}
