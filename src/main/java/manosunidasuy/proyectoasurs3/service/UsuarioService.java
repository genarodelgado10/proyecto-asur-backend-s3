package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.usuario.*;
import manosunidasuy.proyectoasurs3.dto.usuario.admin.UsuarioModificarAdminRq;
import manosunidasuy.proyectoasurs3.dto.usuario.admin.UsuarioResponseAdmin;
import manosunidasuy.proyectoasurs3.enums.TipoDocumento;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.exceptions.*;
import manosunidasuy.proyectoasurs3.mapper.UsuarioMapper;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.utils.EnviarCorreo;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import manosunidasuy.proyectoasurs3.validaciones.CedulaValidar;
import manosunidasuy.proyectoasurs3.validaciones.ValidarCampos;
import manosunidasuy.proyectoasurs3.validaciones.ValidarFormatoPassword;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;
    private PasswordEncoder passwordEncoder;
    private UsuarioMapper usuarioMapper;
    private AuxAdministrativoService auxAdministrativoService;
    private EnviarCorreo enviarCorreo;
    private UsuarioHeader usuarioHeader;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            UsuarioMapper usuarioMapper,
            AuxAdministrativoService auxAdministrativoService,
            EnviarCorreo enviarCorreo,
            UsuarioHeader usuarioHeader
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.usuarioMapper = usuarioMapper;
        this.auxAdministrativoService = auxAdministrativoService;
        this.enviarCorreo = enviarCorreo;
        this.usuarioHeader = usuarioHeader;
    }

    public List<?> listarUsuariosPaginados(Boolean estado, Pageable pageable){
        Usuario user = usuarioHeader.obtenerUsuarioHeader();
        Page<Usuario> usuarioPage;
        if(estado == null){
            usuarioPage = usuarioRepository.findAll(pageable);
        } else {
            usuarioPage = usuarioRepository.findByEstado(estado, pageable);
        }
        if(user.getTipoUsuario() == TipoUsuario.ADMIN){
            return usuarioPage.stream()
                    .map(usuarioMapper::usuarioAAdminDTO)
                    .collect(Collectors.toList());
        } else {
            return usuarioPage.stream()
                    .map(usuarioMapper::usuarioADTO)
                    .collect(Collectors.toList());
        }
    }
    public UsuarioResponseDTO obtenerPorID(Long id){
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        return usuarioMapper.usuarioADTO(usuario.get());
    }

    public UsuarioResponseDTO createUsuario(UsuarioRequestDTO dto) throws IllegalAccessException {
        Usuario usuario = usuarioMapper.requestAUsuario(dto);
        String hashedPassword = passwordEncoder.encode(dto.getPassword());
        usuario.setPassword(hashedPassword);

        if(ValidarCampos.validarCampos(dto) != null){
            throw new CampoNuloException(ValidarCampos.validarCampos(dto));
        }
        if(!ValidarFormatoPassword.validarPassword(dto)){
            throw new FormatoPasswordException();
        }
        if(usuarioRepository.existsByTipoDocumentoAndDocumento(dto.getTipoDocumento(), dto.getDocumento())){
            throw new DocumentoYaExistenteException();
        }
        if (dto.getTipoDocumento() == TipoDocumento.CI){
            if(!CedulaValidar.verificarDigitoVerificador(Integer.parseInt(dto.getDocumento()))){
                throw new DigitoVerificadorException();
            }
        }
        if(usuarioRepository.existsByCorreo(dto.getCorreo())){
            throw new CorreoYaExistenteException();
        }

        usuario = usuarioRepository.save(usuario);
        if(dto.getTipoUsuario() == TipoUsuario.ADMIN || dto.getTipoUsuario() == TipoUsuario.AUXILIAR_ADMINISTRATIVO){
            auxAdministrativoService.crearAdmin(usuario.getCorreo());
        }
        enviarCorreo.enviarCorreo(
                usuario.getCorreo(),
                "Aplicacion ASUR",
                "Bienvenido a ASUR " + usuario.getPriNombre() + " " + usuario.getSegNombre() + " " + usuario.getPriApellido() + "!"
        );
        return usuarioMapper.usuarioADTO(usuario);
    }

    public UsuarioResponseAdmin updateUsuario(Long id, UsuarioModificarAdminRq dto) {
        ValidarCampos.validarCampos(dto);
        ValidarFormatoPassword.validarPassword(dto);
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        usuarioMapper.modificarDatosAdminRequest(usuario.get(), dto);
        usuarioRepository.save(usuario.get());
        return usuarioMapper.usuarioAAdminDTO(usuario.get());
    }

    public void deleteUsuario(Long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        if(usuario.isEmpty()){
            throw new IdUsuarioNoExistenteException();
        }
        usuario.get().setEstado(false);
        usuarioRepository.save(usuario.get());
    }

    public UsuarioEstadoResponse actualizarEstado(Long id){
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        if(usuario.isEmpty()){
            throw new IdUsuarioNoExistenteException();
        }
        if(usuario.get().isEstado()){
            throw new IllegalStateException();
        }
        usuario.get().setEstado(true);
        return usuarioMapper.usuarioAEstadoResp(usuarioRepository.save(usuario.get()));
    }

    public UsuarioModificarResponse modificarDatosPropios(UsuarioModificarRequest dto) {
        Usuario user = usuarioHeader.obtenerUsuarioHeader();

        ValidarCampos.validarCampos(dto);

        boolean mandoActual = StringUtils.hasText(dto.getPasswordActual());
        boolean mandoNueva  = StringUtils.hasText(dto.getPassword());

        if (mandoActual || mandoNueva) {
            if (!mandoActual || !mandoNueva) {
                throw new IllegalArgumentException(
                        "Para cambiar la contraseña, enviá passwordActual y una nueva contraseña válida."
                );
            }

            if (!passwordEncoder.matches(dto.getPasswordActual(), user.getPassword())) {
                throw new IllegalArgumentException("La contraseña actual es incorrecta");
            }

            ValidarFormatoPassword.validarPassword(dto);

            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        usuarioMapper.modificarDatosRequest(user, dto);

        Usuario guardado = usuarioRepository.save(user);
        return usuarioMapper.usuarioAModificarResponse(guardado);
    }
}
