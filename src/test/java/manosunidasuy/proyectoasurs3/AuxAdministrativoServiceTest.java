package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.model.AuxAdmin;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.AuxAdministrativoRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.service.AuxAdministrativoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuxAdministrativoServiceTest {

    @InjectMocks
    private AuxAdministrativoService auxService;

    @Mock
    private AuxAdministrativoRepository auxRepo;

    @Mock
    private UsuarioRepository usuarioRepo;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setCorreo("admin@asur.org");
    }

    @Test
    void testCrearAdminExitoso() {
        when(usuarioRepo.findByCorreo("admin@asur.org")).thenReturn(Optional.of(usuario));

        auxService.crearAdmin("admin@asur.org");

        ArgumentCaptor<AuxAdmin> captor = ArgumentCaptor.forClass(AuxAdmin.class);
        verify(auxRepo, times(1)).save(captor.capture());

        AuxAdmin auxGuardado = captor.getValue();
        assertEquals(1, auxGuardado.getIdUsuario());
    }

    @Test
    void testCrearAdminConCorreoInexistente() {
        when(usuarioRepo.findByCorreo("invalido@correo.com")).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () ->
                auxService.crearAdmin("invalido@correo.com"));

        verify(auxRepo, never()).save(any());
    }
}