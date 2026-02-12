package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.usuario.UsuarioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.usuario.UsuarioRequestUpdate;
import manosunidasuy.proyectoasurs3.dto.usuario.UsuarioResponseDTO;
import manosunidasuy.proyectoasurs3.dto.usuario.UsuarioResponseUpdate;
import manosunidasuy.proyectoasurs3.enums.TipoDocumento;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.mapper.UsuarioMapper;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.service.UsuarioService;

import manosunidasuy.proyectoasurs3.utils.EnviarCorreo;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {

    @Mock private UsuarioRepository usuarioRepository;
    @Mock private UsuarioMapper usuarioMapper;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private EnviarCorreo enviarCorreo;
    @Mock private Authentication authentication;
    @Mock private SecurityContext securityContext;

    @Mock private UsuarioHeader usuarioHeader;

    @InjectMocks private UsuarioService usuarioService;

    @Test
    void testListarUsuarios() {


        Usuario userMock = new Usuario();
        userMock.setTipoUsuario(TipoUsuario.SOCIO);
        when(usuarioHeader.obtenerUsuarioHeader()).thenReturn(userMock);


        Usuario creado = new Usuario();
        creado.setPriNombre("Pedro");
        creado.setSegNombre("Juan");
        creado.setPriApellido("Gonzales");
        creado.setSegApellido("Perez");
        creado.setTipoUsuario(TipoUsuario.SOCIO);
        creado.setCorreo("matifernandezescuder@hotmail.com");

        Usuario creado2 = new Usuario();
        creado2.setPriNombre("Lucía");
        creado2.setSegNombre("María");
        creado2.setPriApellido("Fernández");
        creado2.setSegApellido("Silva");
        creado2.setTipoUsuario(TipoUsuario.SOCIO);
        creado2.setCorreo("lucia.fernandez@example.com");

        Page<Usuario> page = new PageImpl<>(List.of(creado, creado2));


        UsuarioResponseDTO dto1 = new UsuarioResponseDTO();
        dto1.setPriNombre(creado.getPriNombre());
        dto1.setSegNombre(creado.getSegNombre());
        dto1.setPriApellido(creado.getPriApellido());
        dto1.setSegApellido(creado.getSegApellido());
        dto1.setTipoUsuario(creado.getTipoUsuario());
        dto1.setCorreo(creado.getCorreo());

        UsuarioResponseDTO dto2 = new UsuarioResponseDTO();
        dto2.setPriNombre(creado2.getPriNombre());
        dto2.setSegNombre(creado2.getSegNombre());
        dto2.setPriApellido(creado2.getPriApellido());
        dto2.setSegApellido(creado2.getSegApellido());
        dto2.setTipoUsuario(creado2.getTipoUsuario());
        dto2.setCorreo(creado2.getCorreo());


        when(usuarioRepository.findAll(any(Pageable.class))).thenReturn(page);
        when(usuarioMapper.usuarioADTO(creado)).thenReturn(dto1);
        when(usuarioMapper.usuarioADTO(creado2)).thenReturn(dto2);

        Pageable pageable = PageRequest.of(0, 10);
        List<?> resultado = usuarioService.listarUsuariosPaginados(null, pageable);

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals(dto1, resultado.get(0));
        assertEquals(dto2, resultado.get(1));

        verify(usuarioRepository).findAll(pageable);
        verify(usuarioMapper).usuarioADTO(creado);
        verify(usuarioMapper).usuarioADTO(creado2);
    }

    @Test
    void testCrearUsuario() throws IllegalAccessException {

        UsuarioRequestDTO usuario = new UsuarioRequestDTO();
        usuario.setPriNombre("Pedro");
        usuario.setSegNombre("Juan");
        usuario.setPriApellido("Gonzales");
        usuario.setSegApellido("Perez");
        usuario.setTipoDocumento(TipoDocumento.CI);
        usuario.setDocumento("56603856");
        usuario.setFechaNacimiento(LocalDate.of(2004, 8, 23));
        usuario.setId_pais(1);
        usuario.setId_departamento(1);
        usuario.setId_ciudad(1);
        usuario.setCalle("18 de julio");
        usuario.setNroPuerta("1299");
        usuario.setCodPostal("75100");
        usuario.setTipoUsuario(TipoUsuario.SOCIO);
        usuario.setCorreo("matifernandezescuder@hotmail.com");
        usuario.setPassword("holAhola123@");

        Usuario creado = new Usuario();
        creado.setPriNombre("Pedro");
        creado.setSegNombre("Juan");
        creado.setPriApellido("Gonzales");
        creado.setSegApellido("Perez");
        creado.setFechaNacimiento(usuario.getFechaNacimiento());
        creado.setTipoUsuario(usuario.getTipoUsuario());
        creado.setCorreo(usuario.getCorreo());

        UsuarioResponseDTO respuestaMock = new UsuarioResponseDTO();
        respuestaMock.setPriNombre("Pedro");
        respuestaMock.setSegNombre("Juan");
        respuestaMock.setPriApellido("Gonzales");
        respuestaMock.setSegApellido("Perez");
        respuestaMock.setTipoUsuario(TipoUsuario.SOCIO);
        respuestaMock.setCorreo("matifernandezescuder@hotmail.com");

        when(usuarioMapper.usuarioADTO(any(Usuario.class))).thenReturn(respuestaMock);
        when(usuarioMapper.requestAUsuario(any(UsuarioRequestDTO.class))).thenReturn(creado);
        when(passwordEncoder.encode(anyString())).thenReturn("hash123");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(creado);

        UsuarioResponseDTO resultado = usuarioService.createUsuario(usuario);

        assertNotNull(resultado);
        assertEquals("Pedro", resultado.getPriNombre());
        assertEquals("Juan", resultado.getSegNombre());
        assertEquals("Gonzales", resultado.getPriApellido());
        assertEquals("Perez", resultado.getSegApellido());

        verify(usuarioRepository).save(any(Usuario.class));
    }


    @Test
    void testDeleteUsuario() {

        Usuario creado = new Usuario();
        creado.setId(1L);
        creado.setEstado(true);

        when(usuarioRepository.findById(creado.getId())).thenReturn(Optional.of(creado));
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        usuarioService.deleteUsuario(creado.getId());

        ArgumentCaptor<Usuario> captor = ArgumentCaptor.forClass(Usuario.class);
        verify(usuarioRepository).save(captor.capture());

        Usuario usuarioGuardado = captor.getValue();
        assertFalse(usuarioGuardado.isEstado());
    }

    @Test
    void testUpdateUsuario() {

        Usuario creado = new Usuario();
        creado.setId(1L);
        creado.setPriNombre("Pedro");
        creado.setSegNombre("Juan");
        creado.setPriApellido("Gonzales");
        creado.setSegApellido("Perez");
        creado.setEstado(true);

        UsuarioRequestUpdate req = new UsuarioRequestUpdate();
        req.setPriNombre("prueba");
        req.setSegNombre("prueba");
        req.setPriApellido("prueba");
        req.setSegApellido("prueba");
        req.setFechaNacimiento(LocalDate.of(2004, 8, 23));
        req.setId_pais(1);
        req.setId_departamento(1);
        req.setId_ciudad(1);
        req.setCalle("prueba");
        req.setNroPuerta("1299");
        req.setCodPostal("75100");
        req.setPassword("holAhola123@");

        UsuarioResponseUpdate resp = new UsuarioResponseUpdate();
        resp.setPriNombre("prueba");
        resp.setSegNombre("prueba");
        resp.setPriApellido("prueba");
        resp.setSegApellido("prueba");

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(creado));
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));
        when(usuarioMapper.usuarioADTOUpdate(any(Usuario.class))).thenReturn(resp);

        UsuarioResponseUpdate resultado = usuarioService.updateUsuario(1L, req);

        assertNotNull(resultado);
        assertEquals("prueba", resultado.getPriNombre());

        verify(usuarioRepository).save(any(Usuario.class));
    }

}
