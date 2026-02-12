package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.telefono.TelefonoRequestDTO;
import manosunidasuy.proyectoasurs3.dto.telefono.TelefonoRequestDTO.TelefonoIdDTO;
import manosunidasuy.proyectoasurs3.dto.telefono.TelefonoResponseDTO;
import manosunidasuy.proyectoasurs3.enums.TipoTelefono;
import manosunidasuy.proyectoasurs3.mapper.TelefonoMapper;
import manosunidasuy.proyectoasurs3.model.Telefono;
import manosunidasuy.proyectoasurs3.model.Telefono.TelefonoId;
import manosunidasuy.proyectoasurs3.repository.TelefonoRepository;
import manosunidasuy.proyectoasurs3.service.TelefonoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TelefonoServiceTest {

    @Mock
    private TelefonoRepository telefonoRepo;

    @InjectMocks
    private TelefonoService telefonoService;

    @Test
    void testIngresarTelefonos() {

        TelefonoIdDTO idDTO1 = TelefonoIdDTO.builder()
                .idUsuario(1)
                .nroTelefono("12345678")
                .tipoTelefono(TipoTelefono.FIJO)
                .build();

        TelefonoIdDTO idDTO2 = TelefonoIdDTO.builder()
                .idUsuario(1)
                .nroTelefono("12344321")
                .tipoTelefono(TipoTelefono.CELULAR)
                .build();

        TelefonoRequestDTO dto1 = TelefonoRequestDTO.builder()
                .id(idDTO1)
                .build();

        TelefonoRequestDTO dto2 = TelefonoRequestDTO.builder()
                .id(idDTO2)
                .build();


        List<TelefonoRequestDTO> requestDTOs = Arrays.asList(dto1, dto2);


        List<Telefono> telefonos = requestDTOs.stream()
                .map(TelefonoMapper::toEntity)
                .collect(Collectors.toList());

        when(telefonoRepo.saveAll(anyList())).thenReturn(telefonos);

        List<TelefonoResponseDTO> resultado = telefonoService.agregar(requestDTOs);

        assertNotNull(resultado);
        assertEquals("12345678", resultado.get(0).getId().getNroTelefono());
        assertEquals("12344321", resultado.get(1).getId().getNroTelefono());

        verify(telefonoRepo).saveAll(anyList());
    }

    @Test
    void testListarTelefonos() {

        Telefono telefono1 = Telefono.builder()
                .id(TelefonoId.builder()
                        .idUsuario(1)
                        .nroTelefono("12345678")
                        .tipoTelefono(TipoTelefono.FIJO)
                        .build())
                .build();

        Telefono telefono2 = Telefono.builder()
                .id(TelefonoId.builder()
                        .idUsuario(1)
                        .nroTelefono("12344321")
                        .tipoTelefono(TipoTelefono.CELULAR)
                        .build())
                .build();

        List<Telefono> telefonos = Arrays.asList(telefono1, telefono2);

        when(telefonoRepo.findByIdIdUsuario(anyInt())).thenReturn(telefonos);

        List<TelefonoResponseDTO> resultado = telefonoService.listarPorId(1);

        assertNotNull(resultado);
        assertEquals("12345678", resultado.get(0).getId().getNroTelefono());
        assertEquals("12344321", resultado.get(1).getId().getNroTelefono());

        verify(telefonoRepo).findByIdIdUsuario(anyInt());
    }
}
