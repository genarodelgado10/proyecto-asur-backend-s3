package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.espacio.EspacioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.espacio.EspacioResponseDTO;
import manosunidasuy.proyectoasurs3.dto.espacio.EspacioUpdateRequestDTO;
import manosunidasuy.proyectoasurs3.filters.EspacioRepositoryCustom;
import manosunidasuy.proyectoasurs3.mapper.EspacioMapper;
import manosunidasuy.proyectoasurs3.model.Espacio;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.ActividadRepository;
import manosunidasuy.proyectoasurs3.repository.EspacioRepository;
import manosunidasuy.proyectoasurs3.repository.ReservaEspacioRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.service.EspacioService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EspacioServiceTest {

    @Mock
    private EspacioRepository espacioRepository;
    @Mock
    private EspacioMapper espacioMapper;
    @Mock
    private ReservaEspacioRepository reservaEspacioRepository;
    @Mock
    private ActividadRepository actividadRepository;
    @Mock
    private Authentication authentication;
    @Mock
    private SecurityContext securityContext;
    @Mock
    private UsuarioRepository usuarioRepository;
    @Mock
    private EspacioRepositoryCustom espacioRepositoryCustom;


    @InjectMocks
    private EspacioService espacioService;

    @Test
    void crearEspacioTest(){
        Espacio espacio = new Espacio();
        espacio.setNombre("Prueba");
        espacio.setCapacidad(30);
        espacio.setPrecio_socio(BigDecimal.valueOf(30));
        espacio.setPrecio_no_socio(BigDecimal.valueOf(50));
        espacio.setVigprecio(LocalDate.of(2025, 5, 2));
        espacio.setObservacion("Probando");
        espacio.setEstado(false);

        EspacioRequestDTO espacioRequestDTO = new EspacioRequestDTO();
        espacioRequestDTO.setNombre("Prueba");
        espacioRequestDTO.setCapacidad(30);
        espacioRequestDTO.setPrecio_socio(BigDecimal.valueOf(30));
        espacioRequestDTO.setPrecio_no_socio(BigDecimal.valueOf(50));
        espacioRequestDTO.setVigprecio(LocalDate.of(2025, 5, 2));
        espacioRequestDTO.setObservacion("Probando");

        EspacioResponseDTO respuestaMock = new EspacioResponseDTO();
        respuestaMock.setNombre("Prueba");
        respuestaMock.setCapacidad(30);
        respuestaMock.setPrecio_socio(BigDecimal.valueOf(30));
        respuestaMock.setPrecio_no_socio(BigDecimal.valueOf(50));
        respuestaMock.setVigprecio(LocalDate.of(2025, 5, 2));
        respuestaMock.setObservacion("Probando");
        respuestaMock.setEstado(false);

        when(espacioMapper.requestAEspacio(espacioRequestDTO)).thenReturn(espacio);
        when(espacioMapper.espacioADTO(espacio)).thenReturn(respuestaMock);
        when(espacioRepository.save(any(Espacio.class))).thenReturn(espacio);

        EspacioResponseDTO respuesta = espacioService.crearEspacio(espacioRequestDTO);

        assertNotNull(respuesta);
        assertEquals(respuestaMock, respuesta);
    }
    @Test
    void listarEspaciosTest(){
        Espacio espacio1 = new Espacio();
        espacio1.setNombre("Prueba1");
        espacio1.setCapacidad(301);
        espacio1.setPrecio_socio(BigDecimal.valueOf(301));
        espacio1.setPrecio_no_socio(BigDecimal.valueOf(501));
        espacio1.setVigprecio(LocalDate.of(2025, 5, 1));
        espacio1.setObservacion("Probando1");
        espacio1.setEstado(false);

        Espacio espacio2 = new Espacio();
        espacio2.setNombre("Prueba2");
        espacio2.setCapacidad(302);
        espacio2.setPrecio_socio(BigDecimal.valueOf(302));
        espacio2.setPrecio_no_socio(BigDecimal.valueOf(502));
        espacio2.setVigprecio(LocalDate.of(2025, 5, 2));
        espacio2.setObservacion("Probando2");
        espacio2.setEstado(false);

        EspacioResponseDTO respuestaMock1 = new EspacioResponseDTO();
        respuestaMock1.setNombre("Prueba1");
        respuestaMock1.setCapacidad(301);
        respuestaMock1.setPrecio_socio(BigDecimal.valueOf(301));
        respuestaMock1.setPrecio_no_socio(BigDecimal.valueOf(501));
        respuestaMock1.setVigprecio(LocalDate.of(2025, 5, 1));
        respuestaMock1.setObservacion("Probando1");
        respuestaMock1.setEstado(false);

        EspacioResponseDTO respuestaMock2 = new EspacioResponseDTO();
        respuestaMock2.setNombre("Prueba2");
        respuestaMock2.setCapacidad(302);
        respuestaMock2.setPrecio_socio(BigDecimal.valueOf(302));
        respuestaMock2.setPrecio_no_socio(BigDecimal.valueOf(502));
        respuestaMock2.setVigprecio(LocalDate.of(2025, 5, 2));
        respuestaMock2.setObservacion("Probando2");
        respuestaMock2.setEstado(false);

        List<EspacioResponseDTO> listaResponse = List.of(respuestaMock1, respuestaMock2);
        Usuario usuario = new Usuario();

        when(espacioMapper.espacioADTO(espacio1)).thenReturn(respuestaMock1);
        when(espacioMapper.espacioADTO(espacio2)).thenReturn(respuestaMock2);
        when(authentication.getName()).thenReturn("prueba");
        when(usuarioRepository.findByCorreo(anyString())).thenReturn(Optional.of(usuario));
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(espacioRepositoryCustom.filterEspacios(false, null, 0, 10))
                .thenReturn(List.of(espacio1, espacio2));

        SecurityContextHolder.setContext(securityContext);

        List<?> resultado = espacioService.listarEspaciosPorFiltros(false, null,0,10);

        assertNotNull(resultado);
        assertEquals(listaResponse, resultado);
    }
    @Test
    void updateEspacioTest(){
        Espacio espacio = new Espacio();
        espacio.setNombre("Prueba");
        espacio.setCapacidad(30);
        espacio.setPrecio_socio(BigDecimal.valueOf(30));
        espacio.setPrecio_no_socio(BigDecimal.valueOf(50));
        espacio.setVigprecio(LocalDate.of(2025, 5, 2));
        espacio.setObservacion("Probando");
        espacio.setEstado(false);

        EspacioUpdateRequestDTO espacioModRqst = new EspacioUpdateRequestDTO();
        espacioModRqst.setCapacidad(99);
        espacioModRqst.setPrecio_socio(BigDecimal.valueOf(99));
        espacioModRqst.setPrecio_no_socio(BigDecimal.valueOf(999));
        espacioModRqst.setVigprecio(LocalDate.of(2029, 9, 9));
        espacioModRqst.setObservacion("modificado");

        EspacioResponseDTO espacioModRsp = new EspacioResponseDTO();
        espacioModRsp.setNombre("modificado");
        espacioModRsp.setCapacidad(99);
        espacioModRsp.setPrecio_socio(BigDecimal.valueOf(99));
        espacioModRsp.setPrecio_no_socio(BigDecimal.valueOf(999));
        espacioModRsp.setVigprecio(LocalDate.of(2029, 9, 9));
        espacioModRsp.setObservacion("modificado");
        espacioModRsp.setEstado(true);

        when(espacioRepository.findById(any())).thenReturn(Optional.of(espacio));
        when(espacioRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        when(espacioMapper.espacioADTO(espacio)).thenReturn(espacioModRsp);

        EspacioResponseDTO respuesta = espacioService.actualizarEspacio(1, espacioModRqst);

        assertNotNull(respuesta);
        assertEquals(espacioModRsp, respuesta);
    }
    @Test
    void deleteEspacioTest(){
        Espacio espacio = new Espacio();
        espacio.setNombre("Prueba");
        espacio.setCapacidad(30);
        espacio.setPrecio_socio(BigDecimal.valueOf(30));
        espacio.setPrecio_no_socio(BigDecimal.valueOf(50));
        espacio.setVigprecio(LocalDate.of(2025, 5, 2));
        espacio.setObservacion("Probando");
        espacio.setEstado(true);

        when(actividadRepository.existeActividadConInscripcionIniciada(espacio, LocalDate.now())).thenReturn(false);
        when(reservaEspacioRepository.existsByEspacio(espacio)).thenReturn(false);
        when(espacioRepository.findById(1)).thenReturn(Optional.of(espacio));
        when(espacioRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        espacioService.eliminarEspacio(1);

        ArgumentCaptor<Espacio> captor = ArgumentCaptor.forClass(Espacio.class);
        verify(espacioRepository).save(captor.capture());

        Espacio resultado = captor.getValue();
        assertFalse(resultado.getEstado());
    }
}
