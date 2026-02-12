package manosunidasuy.proyectoasurs3;

import jakarta.persistence.EntityManager;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEspacioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEspacioResponseDTO;
import manosunidasuy.proyectoasurs3.exceptions.EspacioNoEncontradoException;
import manosunidasuy.proyectoasurs3.exceptions.ReservaExistenteException;
import manosunidasuy.proyectoasurs3.exceptions.ReservaNoActivaException;
import manosunidasuy.proyectoasurs3.exceptions.ReservaNoEncontradaException;
import manosunidasuy.proyectoasurs3.mapper.ReservaEspacioMapper;
import manosunidasuy.proyectoasurs3.model.Espacio;
import manosunidasuy.proyectoasurs3.model.ReservaEspacio;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.EspacioRepository;
import manosunidasuy.proyectoasurs3.repository.ReservaEspacioRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.service.ReservaEspacioService;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservaEspacioServiceTest {

    @Mock
    private ReservaEspacioRepository reservaEspacioRepository;


    @Mock
    private EspacioRepository espacioRepository;

    @Mock
    private ReservaEspacioMapper reservaEspacioMapper;

    @Mock
    private UsuarioHeader usuarioHeader;

    @Mock
    private EntityManager entityManager;

    @InjectMocks
    private ReservaEspacioService reservaEspacioService;

    @Test
    void crearReservaExitosa() {
        ReservaEspacioRequestDTO dto = new ReservaEspacioRequestDTO();
        dto.setId_espacio(1);
        dto.setFecha_reserva(LocalDate.of(2026, 7, 20));
        dto.setHora_reserva(LocalTime.of(10, 0));
        dto.setDuracion(2);
        dto.setCantidad_personas(10);
        dto.setImp_pagado(new BigDecimal("200"));

        Usuario usuario = Usuario.builder()
                .id(1L)
                .correo("usuario@correo.com")
                .tipoUsuario(TipoUsuario.SOCIO)
                .build();

        Espacio espacio = new Espacio();
        espacio.setId(1);
        espacio.setEstado(true);
        espacio.setNombre("Cancha");
        espacio.setCapacidad(50);
        espacio.setPrecio_socio(new BigDecimal("300"));
        espacio.setPrecio_no_socio(new BigDecimal("500"));

        ReservaEspacio reserva = new ReservaEspacio();
        reserva.setId(1L);
        reserva.setImp_pagado(dto.getImp_pagado());

        ReservaEspacioResponseDTO responseDTO = new ReservaEspacioResponseDTO();

        when(usuarioHeader.obtenerUsuarioHeader()).thenReturn(usuario);
        when(espacioRepository.findById(1)).thenReturn(Optional.of(espacio));
        when(reservaEspacioRepository.existsDuplicated(eq(espacio), any(), any(), anyInt())).thenReturn(false);
        when(reservaEspacioRepository.findByEspacioAndFecha(eq(espacio), any()))
                .thenReturn(Collections.emptyList());
        when(reservaEspacioMapper.requestAReservaEspacio(dto)).thenReturn(reserva);
        when(reservaEspacioRepository.save(any(ReservaEspacio.class))).thenReturn(reserva);
        when(reservaEspacioRepository.saveAndFlush(any(ReservaEspacio.class))).thenReturn(reserva);
        when(reservaEspacioMapper.reservaADTO(reserva)).thenReturn(responseDTO);

        ReservaEspacioResponseDTO response = reservaEspacioService.crearReserva(dto);

        assertNotNull(response);
        verify(entityManager).refresh(reserva);
    }

    @Test
    void CrearReservaUsuarioNoExiste() {

        when(usuarioHeader.obtenerUsuarioHeader())
                .thenThrow(new NoSuchElementException("Usuario no encontrado"));

        ReservaEspacioRequestDTO dto = new ReservaEspacioRequestDTO();
        dto.setId_espacio(1);

        NoSuchElementException ex = assertThrows(
                NoSuchElementException.class,
                () -> reservaEspacioService.crearReserva(dto)
        );
        assertTrue(ex.getMessage().contains("Usuario no encontrado"));
    }

    @Test
    void CrearReservaEspacioNoExiste() {
        Usuario usuario = Usuario.builder()
                .id(1L)
                .correo("usuario@correo.com")
                .tipoUsuario(TipoUsuario.SOCIO)
                .build();

        when(usuarioHeader.obtenerUsuarioHeader()).thenReturn(usuario);
        when(espacioRepository.findById(1)).thenReturn(Optional.empty());

        ReservaEspacioRequestDTO dto = new ReservaEspacioRequestDTO();
        dto.setId_espacio(1);

        EspacioNoEncontradoException ex = assertThrows(
                EspacioNoEncontradoException.class,
                () -> reservaEspacioService.crearReserva(dto)
        );
        assertTrue(ex.getMessage().contains("Espacio no encontrado"));
    }

    @Test
    void CrearReservaEspacioInactivo() {
        Usuario usuario = Usuario.builder()
                .id(1L)
                .correo("usuario@correo.com")
                .tipoUsuario(TipoUsuario.SOCIO)
                .build();

        Espacio espacio = new Espacio();
        espacio.setId(1);
        espacio.setNombre("Gimnasio");
        espacio.setEstado(false);
        espacio.setCapacidad(20);

        when(usuarioHeader.obtenerUsuarioHeader()).thenReturn(usuario);
        when(espacioRepository.findById(1)).thenReturn(Optional.of(espacio));

        ReservaEspacioRequestDTO dto = new ReservaEspacioRequestDTO();
        dto.setId_espacio(1);
        dto.setFecha_reserva(LocalDate.of(2026, 7, 20));
        dto.setHora_reserva(LocalTime.of(10, 0));
        dto.setDuracion(1);
        dto.setCantidad_personas(5);
        dto.setImp_pagado(new BigDecimal("100"));

        ReservaNoActivaException ex = assertThrows(
                ReservaNoActivaException.class,
                () -> reservaEspacioService.crearReserva(dto)
        );
        assertTrue(ex.getMessage().contains("no está disponible"));
    }

    @Test
    void CrearReservaDuplicada() {
        Usuario usuario = Usuario.builder()
                .id(1L)
                .correo("usuario@correo.com")
                .tipoUsuario(TipoUsuario.SOCIO)
                .build();

        Espacio espacio = new Espacio();
        espacio.setId(1);
        espacio.setEstado(true);
        espacio.setNombre("Sala 1");
        espacio.setCapacidad(20);

        when(usuarioHeader.obtenerUsuarioHeader()).thenReturn(usuario);
        when(espacioRepository.findById(1)).thenReturn(Optional.of(espacio));

        when(reservaEspacioRepository.existsDuplicated(eq(espacio), any(), any(), anyInt()))
                .thenReturn(true);

        ReservaEspacioRequestDTO dto = new ReservaEspacioRequestDTO();
        dto.setId_espacio(1);
        dto.setFecha_reserva(LocalDate.of(2026, 7, 20));
        dto.setHora_reserva(LocalTime.of(10, 0));
        dto.setDuracion(1);
        dto.setCantidad_personas(5);
        dto.setImp_pagado(new BigDecimal("100"));

        ReservaExistenteException ex = assertThrows(
                ReservaExistenteException.class,
                () -> reservaEspacioService.crearReserva(dto)
        );
        assertTrue(ex.getMessage().contains("Ya existe una reserva"));
    }

    @Test
    void CrearReservaSolap() {

        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setTipoUsuario(TipoUsuario.SOCIO);
        when(usuarioHeader.obtenerUsuarioHeader()).thenReturn(usuario);


        Espacio espacio = new Espacio();
        espacio.setId(1);
        espacio.setNombre("Sala Multiuso");
        espacio.setEstado(true);
        espacio.setCapacidad(20);
        espacio.setPrecio_socio(new BigDecimal("300"));
        espacio.setPrecio_no_socio(new BigDecimal("500"));

        when(espacioRepository.findById(1)).thenReturn(Optional.of(espacio));


        when(reservaEspacioRepository.existsDuplicated(
                eq(espacio),
                any(LocalDate.class),
                any(LocalTime.class),
                anyInt()
        )).thenReturn(false);


        ReservaEspacio reservaExistente = new ReservaEspacio();
        reservaExistente.setId(1L);
        reservaExistente.setEspacio(espacio);
        reservaExistente.setFecha_reserva(LocalDate.of(2026, 7, 20));
        reservaExistente.setHora_reserva(LocalTime.of(10, 0));
        reservaExistente.setDuracion(2);

        when(reservaEspacioRepository.findByEspacioAndFecha(
                eq(espacio),
                eq(LocalDate.of(2026, 7, 20))
        )).thenReturn(List.of(reservaExistente));


        ReservaEspacioRequestDTO dto = new ReservaEspacioRequestDTO();
        dto.setId_espacio(1);
        dto.setFecha_reserva(LocalDate.of(2026, 7, 20));
        dto.setHora_reserva(LocalTime.of(11, 0));
        dto.setDuracion(1);
        dto.setCantidad_personas(5);
        dto.setImp_pagado(new BigDecimal("100"));


        assertThrows(
                ReservaExistenteException.class,
                () -> reservaEspacioService.crearReserva(dto)
        );
    }

    @Test
    void CancelarReservaExitosa() {
        ReservaEspacio reserva = new ReservaEspacio();
        reserva.setId(5L);
        reserva.setResCancelada(false);

        when(reservaEspacioRepository.findById(5L)).thenReturn(Optional.of(reserva));

        reservaEspacioService.cancelarReserva(5L);

        assertTrue(reserva.getResCancelada());
        verify(reservaEspacioRepository).save(reserva);
    }

    @Test
    void CancelarReservaNoExiste() {
        when(reservaEspacioRepository.findById(999L)).thenReturn(Optional.empty());

        ReservaNoEncontradaException ex = assertThrows(
                ReservaNoEncontradaException.class,
                () -> reservaEspacioService.cancelarReserva(999L)
        );

        assertEquals("El ID de la reserva a cancelar es inválido", ex.getMessage());
    }
}
