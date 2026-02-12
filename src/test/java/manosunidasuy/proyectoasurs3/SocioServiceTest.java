package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.socio.SocioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.socio.SocioResponseDTO;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.exceptions.SocioNoExisteException;
import manosunidasuy.proyectoasurs3.exceptions.UsuarioNoEsSocioException;
import manosunidasuy.proyectoasurs3.mapper.SocioMapper;
import manosunidasuy.proyectoasurs3.model.Socio;
import manosunidasuy.proyectoasurs3.model.Subcomision;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.SocioRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.service.SocioService;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;


import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SocioServiceTest {
    @Mock
    private SocioRepository socioRepository;
    @Mock
    private UsuarioHeader usuarioHeader;

    @Mock
    private SocioMapper socioMapper;


    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private SocioService socioService;

    @Test
    void crearSocioConAdmin_deberiaCrearSocioCuandoUsuarioEsSocio() {
        SocioRequestDTO requestDTO = new SocioRequestDTO();
        Socio socio = new Socio();
        Usuario usuario = new Usuario();
        usuario.setTipoUsuario(TipoUsuario.SOCIO);
        socio.setUsuario(usuario);

        SocioResponseDTO expectedResponse = new SocioResponseDTO();

        when(socioMapper.requestDTO(requestDTO)).thenReturn(socio);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(socioRepository.save(socio)).thenReturn(socio);
        when(socioMapper.socioDTO(socio)).thenReturn(expectedResponse);

        SocioResponseDTO result = socioService.crearSocioConAdmin(requestDTO, 1L);

        assertEquals(expectedResponse, result);
    }

    @Test
    void crearSocioConAdmin_deberiaLanzarExcepcionSiUsuarioNoEsSocio() {
        SocioRequestDTO requestDTO = new SocioRequestDTO();
        Socio socio = new Socio();
        Usuario usuario = new Usuario();
        usuario.setTipoUsuario(TipoUsuario.ADMIN);
        socio.setUsuario(usuario);

        when(socioMapper.requestDTO(requestDTO)).thenReturn(socio);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        assertThrows(UsuarioNoEsSocioException.class, () -> {
            socioService.crearSocioConAdmin(requestDTO, 1L);
        });
    }
    @Test
    void modificarSocio_deberiaModificarSocioExistente() {
        SocioRequestDTO requestDTO = new SocioRequestDTO();
        Socio existente = new Socio();
        existente.setId(1);
        Socio modificado = new Socio();
        modificado.setSubcomision(new Subcomision());

        SocioResponseDTO responseDTO = new SocioResponseDTO();

        when(socioRepository.findById(1)).thenReturn(Optional.of(existente));
        when(socioMapper.requestDTO(requestDTO)).thenReturn(modificado);
        when(socioRepository.save(existente)).thenReturn(existente);
        when(socioMapper.socioDTO(existente)).thenReturn(responseDTO);

        SocioResponseDTO result = socioService.modificarSocio(1, requestDTO);

        assertEquals(responseDTO, result);
        assertEquals(modificado.getSubcomision(), existente.getSubcomision());
    }
    @Test
    void obtenerSocioPorID_deberiaRetornarSocioSiExiste() {
        Socio socio = new Socio();
        SocioResponseDTO dto = new SocioResponseDTO();

        when(socioRepository.findById(1)).thenReturn(Optional.of(socio));
        when(socioMapper.socioDTO(socio)).thenReturn(dto);

        SocioResponseDTO result = socioService.obtenerSocioPorID(1);

        assertEquals(dto, result);
    }

    @Test
    void obtenerSocioPorID_deberiaLanzarExcepcionSiNoExiste() {
        when(socioRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(SocioNoExisteException.class, () -> {
            socioService.obtenerSocioPorID(1);
        });
    }
    @Test
    void eliminarSocio_deberiaMarcarSocioComoInactivo() {
        Usuario usuario = new Usuario();
        usuario.setTipoUsuario(TipoUsuario.SOCIO);
        Socio socio = new Socio();
        socio.setUsuario(usuario);
        socio.setCategoria("ACTIVO");

        when(socioRepository.findById(1)).thenReturn(Optional.of(socio));

        socioService.eliminarSocio(1);

        assertEquals(TipoUsuario.NO_SOCIO, usuario.getTipoUsuario());
        assertEquals("INACTIVO", socio.getCategoria());
        verify(usuarioRepository).save(usuario);
        verify(socioRepository).save(socio);
    }

    @Test
    void listarSocios_deberiaRetornarListaDeDTOs() {
        Pageable pageable = PageRequest.of(0, 10);
        Socio socio = new Socio();
        SocioResponseDTO dto = new SocioResponseDTO();


        Usuario usuario = new Usuario();
        usuario.setTipoUsuario(TipoUsuario.SOCIO);

        when(usuarioHeader.obtenerUsuarioHeader()).thenReturn(usuario);

        when(socioRepository.findAll(pageable))
                .thenReturn(new PageImpl<>(List.of(socio)));
        when(socioMapper.socioDTO(socio))
                .thenReturn(dto);

        List<?> result = socioService.listarSocios(pageable);

        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));
    }


}
