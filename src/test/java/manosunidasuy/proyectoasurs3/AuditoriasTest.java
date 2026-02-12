package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.model.AudUsuario;
import manosunidasuy.proyectoasurs3.repository.AudUsuarioRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.service.AuditoriaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuditoriasTest {
    @Mock
    private AudUsuarioRepository audUsuarioRepository;
    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private AuditoriaService auditoriaService;

    @Test
    void listarTest(){
        AudUsuario audUsuario1 = new AudUsuario();
        audUsuario1.setTerminal("prueba");
        audUsuario1.setOperacion("prueba");
        audUsuario1.setFechaHora(LocalDateTime.of(2025,4, 5, 16, 30));
        audUsuario1.setIdUsuario(1);
        audUsuario1.setTablaAfectada("prueba");

        AudUsuario audUsuario2 = new AudUsuario();
        audUsuario2.setTerminal("prueba2");
        audUsuario2.setOperacion("prueba2");
        audUsuario2.setFechaHora(LocalDateTime.of(2025,4, 5, 16, 30));
        audUsuario2.setIdUsuario(1);
        audUsuario2.setTablaAfectada("prueba2");

        Pageable pageable = PageRequest.of(0, 10);
        Page<AudUsuario> lista = new PageImpl<>(List.of(audUsuario1, audUsuario2));

        when(audUsuarioRepository.findByIdUsuario(any(), any())).thenReturn(lista);

        List<AudUsuario> resultado = auditoriaService.listar(1, pageable);

        assertNotNull(resultado); //Valido si el resultado no es nulo
        //Valido uno de los parametros de las listas
        assertEquals(2, resultado.size());
        assertEquals(audUsuario1, resultado.get(0));
        assertEquals(audUsuario2, resultado.get(1));
    }
}
