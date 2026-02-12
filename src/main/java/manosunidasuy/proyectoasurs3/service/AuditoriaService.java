package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.filters.AudUsuarioRepositoryCustom;
import manosunidasuy.proyectoasurs3.model.AudUsuario;
import manosunidasuy.proyectoasurs3.repository.AudUsuarioRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AuditoriaService {

    private AudUsuarioRepositoryCustom audUsuarioRepositoryCustom;
    private AudUsuarioRepository audUsuarioRepository;
    private UsuarioRepository usuarioRepository;

    public AuditoriaService(
            AudUsuarioRepository audUsuarioRepository,
            UsuarioRepository usuarioRepository,
            AudUsuarioRepositoryCustom audUsuarioRepositoryCustom
    ) {
        this.audUsuarioRepository = audUsuarioRepository;
        this.usuarioRepository = usuarioRepository;
        this.audUsuarioRepositoryCustom = audUsuarioRepositoryCustom;
    }

    // Listar auditorias
    public List<AudUsuario> listar(Integer id, Pageable pageable) {
        Page<AudUsuario> audUsuarioPage;
        if (id == null) {
            audUsuarioPage = audUsuarioRepository.findAll(pageable);
        } else {
            audUsuarioPage = audUsuarioRepository.findByIdUsuario(id, pageable);
        }
        return audUsuarioPage.stream().collect(Collectors.toList());
    }

    public List<AudUsuario> listarConFiltros(
            Integer idUsuario,
            String operacion,
            LocalDate desde,
            LocalDate hasta
    ) {
        LocalDateTime desdeTime = null;
        LocalDateTime hastaTime = null;
        if (desde != null) {
            desdeTime = desde.atStartOfDay();
        }
        if (hasta != null) {
            hastaTime = hasta.atTime(23, 59, 59);
        }
        return audUsuarioRepositoryCustom.buscarPorFiltros(desdeTime, hastaTime, idUsuario, operacion);
    }
    public Map<Integer, String> obtenerMapaUsuarios() {
        Map<Integer, String> mapa = new HashMap<>();

        usuarioRepository.findAll().forEach(u -> {
            String nombreCompleto = u.getPriNombre() + " " + u.getPriApellido();
            mapa.put((int) u.getId(), nombreCompleto);
        });

        return mapa;
    }
}
