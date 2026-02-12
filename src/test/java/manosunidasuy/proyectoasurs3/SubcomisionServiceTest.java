package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.dto.subcomision.SubcomisionRequest;
import manosunidasuy.proyectoasurs3.dto.subcomision.SubcomisionResponse;
import manosunidasuy.proyectoasurs3.mapper.SubcomisionMapper;
import manosunidasuy.proyectoasurs3.model.Subcomision;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.SubcomisionesRepository;
import manosunidasuy.proyectoasurs3.service.SubcomisionesService;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SubcomisionServiceTest {

    @Mock
    private SubcomisionesRepository subcomisionesRepository;
    @Mock
    private UsuarioHeader usuarioHeader;


    @Mock
    private SubcomisionMapper subcomisionMapper;


    @InjectMocks
    private SubcomisionesService subcomisionesService;

    private SubcomisionRequest request;
    private Subcomision entity;
    private SubcomisionResponse response;

    @BeforeEach
    void setup() {
        request = new SubcomisionRequest();
        request.setNombre("Juveniles");
        request.setDescripcion("Grupo juvenil");

        entity = Subcomision.builder()
                .idSubcomision(1)
                .nombre("Juveniles")
                .descripcion("Grupo juvenil")
                .build();

        response = SubcomisionResponse.builder()
                .nombre("Juveniles")
                .descripcion("Grupo juvenil")
                .build();
    }

    @Test
    void testCrearSubcomision() {

        when(subcomisionMapper.dtoASubcom(request)).thenReturn(entity);
        when(subcomisionesRepository.save(entity)).thenReturn(entity);
        when(subcomisionMapper.subcomAResp(entity)).thenReturn(response);

        SubcomisionResponse resultado = subcomisionesService.crearSubcomision(request);

        assertNotNull(resultado);
        assertEquals("Juveniles", resultado.getNombre());
        verify(subcomisionesRepository).save(entity);
    }

    @Test
    void testListarSubcomisiones() {
        List<Subcomision> lista = Collections.singletonList(entity);

        Usuario usuario = new Usuario();

        when(usuarioHeader.obtenerUsuarioHeader()).thenReturn(usuario);

        when(subcomisionesRepository.findAll(any(PageRequest.class)))
                .thenReturn(new PageImpl<>(lista));

        when(subcomisionMapper.subcomAResp(entity)).thenReturn(response);

        List<?> resultado = subcomisionesService.listarSubcomisiones(PageRequest.of(0, 10));

        assertEquals(1, resultado.size());
        verify(subcomisionesRepository).findAll(any(PageRequest.class));
    }

    @Test
    void testEliminarSubcomisionExistente() {
        when(subcomisionesRepository.findById(1)).thenReturn(Optional.of(entity));

        subcomisionesService.eliminarSubcomision(1);

        verify(subcomisionesRepository).delete(entity);
    }

    @Test
    void testEliminarSubcomisionInexistente() {
        when(subcomisionesRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(NullPointerException.class, () -> subcomisionesService.eliminarSubcomision(1));
    }
}

