package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.perfil.PerfilRequestDTO;
import manosunidasuy.proyectoasurs3.dto.perfil.PerfilResponseDTO;
import manosunidasuy.proyectoasurs3.mapper.PerfilMapper;
import manosunidasuy.proyectoasurs3.model.Perfil;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.PerfilRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.service.PerfilService;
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

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PerfilServiceTest {

    @Mock
    private PerfilRepository perfilRepository;

    @Mock
    private PerfilMapper perfilMapper;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private UsuarioHeader usuarioHeader;

    @InjectMocks
    private PerfilService perfilService;

    @Test
    void testCrearPerfil(){
        PerfilRequestDTO perfilRq = new PerfilRequestDTO();
        perfilRq.setNom_perfil("prueba");
        perfilRq.setDes_perfil("Esto es una prueba");

        Perfil perfil = new Perfil();
        perfil.setNombre(perfilRq.getNom_perfil());
        perfil.setDescripcion(perfilRq.getDes_perfil());
        perfil.setEstado(false);

        PerfilResponseDTO perfilRs = new PerfilResponseDTO();
        perfilRs.setNom_perfil(perfilRq.getNom_perfil());
        perfilRs.setDes_perfil(perfilRq.getDes_perfil());
        perfilRs.setEstado(false);

        when(perfilMapper.requestAPerfil(any(PerfilRequestDTO.class))).thenReturn(perfil);
        when(perfilMapper.perfilADTO(any(Perfil.class))).thenReturn(perfilRs);
        when(perfilRepository.save(any(Perfil.class))).thenReturn(perfil);

        PerfilResponseDTO resultado = perfilService.crearPerfil(perfilRq);

        assertNotNull(resultado);
        assertEquals(perfilRs.getNom_perfil(), resultado.getNom_perfil());
        assertEquals(perfilRs.getDes_perfil(), resultado.getDes_perfil());
    }

    @Test
    void testObtenerPerfilesPorEstado(){
        Perfil perfil1 = new Perfil();
        perfil1.setId(1);
        perfil1.setNombre("Prueba");
        perfil1.setDescripcion("probando");
        perfil1.setEstado(true);

        Perfil perfil2 = new Perfil();
        perfil2.setId(2);
        perfil2.setNombre("Prueba2");
        perfil2.setDescripcion("probando2");
        perfil2.setEstado(false);

        List<Perfil> listaPerfiles = List.of(perfil1, perfil2);

        PerfilResponseDTO perfilDTO1 = new PerfilResponseDTO();
        perfilDTO1.setNom_perfil(perfil1.getNombre());
        perfilDTO1.setDes_perfil(perfil1.getDescripcion());
        perfilDTO1.setEstado(perfil1.getEstado());

        PerfilResponseDTO perfilDTO2 = new PerfilResponseDTO();
        perfilDTO2.setNom_perfil(perfil2.getNombre());
        perfilDTO2.setDes_perfil(perfil2.getDescripcion());
        perfilDTO2.setEstado(perfil2.getEstado());

        Page<Perfil> page = new PageImpl<>(listaPerfiles);

        Usuario usuario = new Usuario();
        when(usuarioHeader.obtenerUsuarioHeader()).thenReturn(usuario);
        when(perfilRepository.findAll(any(Pageable.class))).thenReturn(page);
        when(perfilMapper.perfilADTO(perfil1)).thenReturn(perfilDTO1);
        when(perfilMapper.perfilADTO(perfil2)).thenReturn(perfilDTO2);

        Pageable pageable = PageRequest.of(0, 10);

        List<?> resultado = perfilService.getAllPerfilesByEstado(null, pageable);

        assertNotNull(resultado);
        assertEquals(perfilDTO1, resultado.get(0));
        assertEquals(perfilDTO2, resultado.get(1));
    }

    @Test
    void testModificarPerfil(){
        Perfil perfil = new Perfil();
        perfil.setId(1);
        perfil.setNombre("Prueba");
        perfil.setDescripcion("probando");
        perfil.setEstado(true);

        PerfilRequestDTO perfilModificado = new PerfilRequestDTO();
        perfilModificado.setNom_perfil("Modificado");
        perfilModificado.setDes_perfil("Modificacion");

        Perfil perfilActualizado = new Perfil();
        perfilActualizado.setId(1);
        perfilActualizado.setNombre(perfilModificado.getNom_perfil());
        perfilActualizado.setDescripcion(perfilModificado.getDes_perfil());
        perfilActualizado.setEstado(true);

        PerfilResponseDTO perfilDTO = new PerfilResponseDTO();
        perfilDTO.setNom_perfil(perfilActualizado.getNombre());
        perfilDTO.setDes_perfil(perfilActualizado.getDescripcion());
        perfilDTO.setEstado(perfilActualizado.getEstado());

        when(perfilRepository.findById(perfil.getId())).thenReturn(Optional.of(perfil));
        when(perfilRepository.save(any(Perfil.class))).thenReturn(perfil);
        when(perfilMapper.perfilADTO(perfilActualizado)).thenReturn(perfilDTO);

        PerfilResponseDTO respuesta = perfilService.modificarPerfil(perfil.getId(), perfilModificado);

        assertNotNull(respuesta);
        assertEquals(perfilModificado.getNom_perfil(), respuesta.getNom_perfil());
        assertEquals(perfilModificado.getDes_perfil(), respuesta.getDes_perfil());
    }

    @Test
    void testEliminarPerfil(){
        Perfil perfil = new Perfil();
        perfil.setId(1);
        perfil.setNombre("Prueba");
        perfil.setDescripcion("Probando");
        perfil.setEstado(true);

        when(perfilRepository.findById(perfil.getId())).thenReturn(Optional.of(perfil));
        when(perfilRepository.save(any(Perfil.class))).thenAnswer(invocation -> invocation.getArgument(0));

        perfilService.eliminarPerfil(1);

        ArgumentCaptor<Perfil> captor = ArgumentCaptor.forClass(Perfil.class);
        verify(perfilRepository).save(captor.capture());

        Perfil perfilGuardado = captor.getValue();
        assertEquals(false, perfilGuardado.getEstado());
    }
}
