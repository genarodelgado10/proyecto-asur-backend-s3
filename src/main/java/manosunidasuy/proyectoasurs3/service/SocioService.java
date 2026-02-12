package manosunidasuy.proyectoasurs3.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.exceptions.IdUsuarioNoExistenteException;
import manosunidasuy.proyectoasurs3.exceptions.SocioNoExisteException;
import manosunidasuy.proyectoasurs3.exceptions.UsuarioNoEsSocioException;
import manosunidasuy.proyectoasurs3.mapper.SocioMapper;
import manosunidasuy.proyectoasurs3.model.Socio;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.SocioRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import manosunidasuy.proyectoasurs3.dto.socio.SocioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.socio.SocioResponseDTO;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SocioService {
    private final SocioRepository socioRepository;
    private final SocioMapper socioMapper;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioHeader usuarioHeader;

    public SocioResponseDTO crearSocioConAdmin(SocioRequestDTO dto, Long idUsuario){
        Socio socio = socioMapper.requestDTO(dto);
        socio.setUsuario(usuarioRepository.findById(idUsuario).get());
        if(socio.getUsuario().getTipoUsuario() != TipoUsuario.SOCIO){
            throw new UsuarioNoEsSocioException();
        }
        return socioMapper.socioDTO(socioRepository.save(socio));
    }

    public SocioResponseDTO crearSocio(SocioRequestDTO dto){
        Socio socio = socioMapper.requestDTO(dto);
        if(socio.getUsuario().getTipoUsuario() != TipoUsuario.SOCIO){
            throw new UsuarioNoEsSocioException();
        }
        return socioMapper.socioDTO(socioRepository.save(socio));
    }
    public SocioResponseDTO modificarSocio(Integer id, SocioRequestDTO dto){
        Optional<Socio> socio = socioRepository.findById(id);
        Socio modificado = socioMapper.requestDTO(dto);

        if(socio.isEmpty()){
            throw new SocioNoExisteException("Socio no encontrado.");
        }

        socio.get().setSubcomision(modificado.getSubcomision());
        socio.get().setUsuario(modificado.getUsuario());
        socio.get().setCategoria(modificado.getCategoria());
        socio.get().setLenguaSenas(modificado.getLenguaSenas());
        socio.get().setDificultadAuditiva(modificado.getDificultadAuditiva());

        return socioMapper.socioDTO(socioRepository.save(socio.get()));
    }
    public List<?> listarSocios(Pageable pageable){
        Usuario user = usuarioHeader.obtenerUsuarioHeader();
        if(user.getTipoUsuario() == TipoUsuario.ADMIN){
            return socioRepository.findAll(pageable).stream().map(socioMapper::socioAAdminDTO).collect(Collectors.toList());
        } else {
            return socioRepository.findAll(pageable).stream().map(socioMapper::socioDTO).collect(Collectors.toList());
        }
    }

    public SocioResponseDTO obtenerSocioPorID(Integer id) {
        Optional<Socio> socio = socioRepository.findById(id);
        if(socio.isEmpty()){
            throw new SocioNoExisteException("Socio no encontrado");
        }
        return socioMapper.socioDTO(socio.get());
    }

    public void eliminarSocio(Integer id){
        Optional<Socio> socio = socioRepository.findById(id);
        if(socio.isEmpty()){
            throw new SocioNoExisteException("Socio no encontrado.");
        }
        socio.get().getUsuario().setTipoUsuario(TipoUsuario.NO_SOCIO);
        socio.get().setCategoria("INACTIVO");
        usuarioRepository.save(socio.get().getUsuario());
        socioRepository.save(socio.get());
    }

    public SocioResponseDTO obtenerSocioPorUsuario(Long idUsuario) {
        Socio socio = socioRepository.findByUsuarioId(idUsuario)
                .orElseThrow(() -> new SocioNoExisteException("Socio no encontrado."));
        return socioMapper.socioDTO(socio);
    }


    public SocioResponseDTO modificarSocioNuevo(Integer id, SocioRequestDTO dto){
        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new SocioNoExisteException("Socio no encontrado."));

        socioMapper.actualizarEntidadNuevo(socio, dto);

        return socioMapper.socioDTO(socioRepository.save(socio));
    }

    public SocioResponseDTO crearOActualizarSocioDesdeAdmin(SocioRequestDTO dto, Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(IdUsuarioNoExistenteException::new);

        if (usuario.getTipoUsuario() != TipoUsuario.SOCIO) {
            throw new UsuarioNoEsSocioException();
        }

        Optional<Socio> socioOpt = socioRepository.findByUsuarioId(idUsuario);
        Socio socio = socioOpt.orElseGet(Socio::new);

        socio.setUsuario(usuario);
        socio.setCategoria(dto.getCategoria());
        socio.setDificultadAuditiva(dto.getDificultadAuditiva());
        socio.setLenguaSenas(dto.getLenguaSenas());
        socio.setSubcomision(null);

        return socioMapper.socioDTO(socioRepository.save(socio));
    }

}


