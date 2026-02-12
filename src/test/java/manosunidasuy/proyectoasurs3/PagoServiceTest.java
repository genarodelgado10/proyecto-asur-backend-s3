package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.pago.*;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.exceptions.EntidadNoEncontradaException;
import manosunidasuy.proyectoasurs3.exceptions.PagoInvalidoException;
import manosunidasuy.proyectoasurs3.filters.PagoRepositoryCustom;
import manosunidasuy.proyectoasurs3.model.*;
import manosunidasuy.proyectoasurs3.repository.*;
import manosunidasuy.proyectoasurs3.service.PagoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PagoServiceTest {

    @Mock private PagoRepository pagoRepository;
    @Mock private UsuarioRepository usuarioRepository;
    @Mock private ActividadRepository actividadRepository;
    @Mock private ReservaEspacioRepository reservaEspacioRepository;
    @Mock private PagoRepositoryCustom pagoRepositoryCustom;

    @InjectMocks
    private PagoService pagoService;

    @Test
    void testCrearPagoCuotaExitoso() {
        PagoCuotaRequestDTO dto = PagoCuotaRequestDTO.builder()
                .fechaCobro(LocalDate.now().minusDays(1))
                .monto(BigDecimal.valueOf(1500))
                .formaCobro(TipoCobro.TRANSFER)
                .idUsuario(1L)
                .build();

        Usuario usuario = Usuario.builder().id(1L).tipoUsuario(TipoUsuario.SOCIO).build();

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(pagoRepository.save(any())).thenAnswer(inv -> {
            Pago pago = inv.getArgument(0);
            pago.setId(10L);
            return pago;
        });

        PagoCuotaResponseDTO response = pagoService.crearPagoCuota(dto);

        assertNotNull(response);
        //assertEquals(10L, response.getId());
        assertEquals(new BigDecimal("1500"), response.getMonto());
        assertEquals(TipoCobro.TRANSFER, response.getFormaCobro());
    }

    @Test
    void testCrearPagoActividadExitoso() {
        PagoActividadReservaRequestDTO dto = PagoActividadReservaRequestDTO.builder()
                .fechaCobro(LocalDate.now().minusDays(1))
                .monto(BigDecimal.valueOf(1800))
                .formaCobro(TipoCobro.CREDITO)
                .idUsuario(1L)
                .idActividad(2L)
                .build();

        Usuario usuario = Usuario.builder().id(1L).tipoUsuario(TipoUsuario.NO_SOCIO).build();
        Actividad actividad = new Actividad();
        actividad.setId(2L);

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(actividadRepository.findById(2L)).thenReturn(Optional.of(actividad));
        when(pagoRepository.save(any())).thenAnswer(inv -> {
            Pago pago = inv.getArgument(0);
            pago.setId(20L);
            return pago;
        });

        PagoActividadReservaResponseDTO response = pagoService.crearPagoActividadOReserva(dto);

        assertNotNull(response);
        //assertEquals(20L, response.getId());
        assertEquals(new BigDecimal("1800"), response.getMonto());
        assertEquals(2L, response.getIdActividad());
    }

    @Test
    void testCrearPagoReservaExitoso() {
        PagoActividadReservaRequestDTO dto = PagoActividadReservaRequestDTO.builder()
                .fechaCobro(LocalDate.now().minusDays(1))
                .monto(BigDecimal.valueOf(2000))
                .formaCobro(TipoCobro.DEBITO)
                .idUsuario(1L)
                .idReserva(3L)
                .build();

        Usuario usuario = Usuario.builder().id(1L).tipoUsuario(TipoUsuario.NO_SOCIO).build();
        ReservaEspacio reserva = new ReservaEspacio();
        reserva.setId(3L);

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(reservaEspacioRepository.findById(3L)).thenReturn(Optional.of(reserva));
        when(pagoRepository.save(any())).thenAnswer(inv -> {
            Pago pago = inv.getArgument(0);
            pago.setId(30L);
            return pago;
        });

        PagoActividadReservaResponseDTO response = pagoService.crearPagoActividadOReserva(dto);

        assertNotNull(response);
        //assertEquals(30L, response.getId());
        assertEquals(new BigDecimal("2000"), response.getMonto());
        assertEquals(3L, response.getIdReserva());
    }

    @Test
    void testModificarPagoCuotaExitoso() {
        PagoCuotaRequestDTO dto = PagoCuotaRequestDTO.builder()
                .fechaCobro(LocalDate.now().minusDays(1))
                .monto(BigDecimal.valueOf(1900))
                .formaCobro(TipoCobro.EFECTIVO)
                .idUsuario(1L)
                .build();

        Usuario usuario = Usuario.builder().id(1L).tipoUsuario(TipoUsuario.SOCIO).build();
        Pago pagoExistente = new Pago();
        pagoExistente.setId(70L);

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(pagoRepository.findById(70L)).thenReturn(Optional.of(pagoExistente));
        when(pagoRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        PagoCuotaResponseDTO response = pagoService.modificarPagoCuota(70L, dto);

        assertNotNull(response);
        //assertEquals(70L, response.getId());
        assertEquals(new BigDecimal("1900"), response.getMonto());
        assertEquals(TipoCobro.EFECTIVO, response.getFormaCobro());
    }

    @Test
    void testEliminarPagoExitoso() {
        Pago pago = new Pago();
        pago.setId(100L);

        when(pagoRepository.findById(100L)).thenReturn(Optional.of(pago));

        pagoService.eliminarPago(100L);

        verify(pagoRepository).findById(100L);
        verify(pagoRepository).delete(pago);
    }

    @Test
    void testCrearPagoCuotaConUsuarioInexistente() {
        PagoCuotaRequestDTO dto = PagoCuotaRequestDTO.builder()
                .fechaCobro(LocalDate.now().minusDays(1))
                .monto(BigDecimal.valueOf(1200))
                .formaCobro(TipoCobro.EFECTIVO)
                .idUsuario(99L)
                .build();

        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        Exception ex = assertThrows(EntidadNoEncontradaException.class, () ->
                pagoService.crearPagoCuota(dto)
        );

        assertEquals("Usuario no encontrado con id: 99", ex.getMessage());
    }

    @Test
    void testCrearPagoCuotaConMontoInvalido() {
        PagoCuotaRequestDTO dto = PagoCuotaRequestDTO.builder()
                .fechaCobro(LocalDate.now().minusDays(1))
                .monto(BigDecimal.ZERO)
                .formaCobro(TipoCobro.EFECTIVO)
                .idUsuario(1L)
                .build();

        Exception ex = assertThrows(PagoInvalidoException.class, () ->
                pagoService.crearPagoCuota(dto)
        );

        assertEquals("El monto debe ser mayor a 0.", ex.getMessage());
    }

    @Test
    void testCrearPagoActividadSinActividadNiReserva() {
        PagoActividadReservaRequestDTO dto = PagoActividadReservaRequestDTO.builder()
                .fechaCobro(LocalDate.now().minusDays(1))
                .monto(BigDecimal.valueOf(1500))
                .formaCobro(TipoCobro.EFECTIVO)
                .idUsuario(1L)
                .build();

        Exception ex = assertThrows(PagoInvalidoException.class, () ->
                pagoService.crearPagoActividadOReserva(dto)
        );

        assertEquals("Debe asociar el pago a una actividad o a una reserva.", ex.getMessage());
    }

    @Test
    void testCrearPagoActividadConAmbasReferencias() {
        PagoActividadReservaRequestDTO dto = PagoActividadReservaRequestDTO.builder()
                .fechaCobro(LocalDate.now().minusDays(1))
                .monto(BigDecimal.valueOf(1500))
                .formaCobro(TipoCobro.EFECTIVO)
                .idUsuario(1L)
                .idActividad(2L)
                .idReserva(3L)
                .build();

        Exception ex = assertThrows(PagoInvalidoException.class, () ->
                pagoService.crearPagoActividadOReserva(dto)
        );

        assertEquals("El pago no puede estar asociado a actividad y reserva al mismo tiempo.", ex.getMessage());
    }
}
