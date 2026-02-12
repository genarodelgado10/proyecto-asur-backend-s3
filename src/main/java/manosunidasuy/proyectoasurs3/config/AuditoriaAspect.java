package manosunidasuy.proyectoasurs3.config;

import jakarta.servlet.http.HttpServletRequest;
import manosunidasuy.proyectoasurs3.dto.passwordReset.PasswordResetRequest;
import manosunidasuy.proyectoasurs3.dto.passwordReset.PasswordResetRequestCorreo;
import manosunidasuy.proyectoasurs3.dto.usuario.UsuarioRequestDTO;
import manosunidasuy.proyectoasurs3.model.AudUsuario;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.AudUsuarioRepository;
import manosunidasuy.proyectoasurs3.repository.PasswordResetRepository;
import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.Optional;

@Aspect
@Component
public class AuditoriaAspect {

    @Autowired
    private AudUsuarioRepository audUsuarioRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordResetRepository passwordResetRepository;

    @Autowired
    private UsuarioHeader usuarioHeader;

    /**
     * Se ejecuta después de cualquier método de los services
     * (excepto los anotados o marcados con @AuditIgnore).
     */
    @AfterReturning(
            "execution(* manosunidasuy.proyectoasurs3.service..*(..)) && " +
                    "!@within(manosunidasuy.proyectoasurs3.utils.AuditIgnore) && " +
                    "!@annotation(manosunidasuy.proyectoasurs3.utils.AuditIgnore)"
    )
    public void auditar(JoinPoint joinPoint) {

        AudUsuario aud = new AudUsuario();
        aud.setFechaHora(LocalDateTime.now());
        aud.setOperacion(determinarOperacion(joinPoint.getSignature().getName()));

        // ========= Terminal / IP =========
        ServletRequestAttributes attrs =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs != null) {
            HttpServletRequest request = attrs.getRequest();
            String terminal = request.getHeader("X-Forwarded-For");
            if (terminal == null) {
                terminal = request.getRemoteAddr();
            }
            aud.setTerminal(terminal);
        }


        int idUsuarioAuditoria = obtenerIdUsuario(); // 0 si no hay usuario autenticado


        if (idUsuarioAuditoria == 0) {
            for (Object arg : joinPoint.getArgs()) {

                // Alta de usuario público (registro)
                if (arg instanceof UsuarioRequestDTO dto) {
                    Optional<Usuario> usuarioOpt = usuarioRepository.findByCorreo(dto.getCorreo());
                    if (usuarioOpt.isPresent()) {
                        idUsuarioAuditoria = (int) usuarioOpt.get().getId();
                        break;
                    }

                    // Algunos métodos pueden recibir directamente el correo como String
                } else if (arg instanceof String correo) {
                    Optional<Usuario> usuarioOpt = usuarioRepository.findByCorreo(correo);
                    if (usuarioOpt.isPresent()) {
                        idUsuarioAuditoria = (int) usuarioOpt.get().getId();
                        break;
                    }

                    // Flujo de reset de contraseña (correo)
                } else if (arg instanceof PasswordResetRequestCorreo correoReq) {
                    Optional<Usuario> usuarioOpt =
                            usuarioRepository.findByCorreo(correoReq.getCorreo());
                    if (usuarioOpt.isPresent()) {
                        idUsuarioAuditoria = (int) usuarioOpt.get().getId();
                        break;
                    }

                    // Flujo de reset de contraseña (token)
                } else if (arg instanceof PasswordResetRequest passwordReset) {
                    Usuario usuario =
                            passwordResetRepository.findByToken(passwordReset.getToken())
                                    .getUsuario();
                    idUsuarioAuditoria = (int) usuario.getId();
                    break;

                    // NUEVO: métodos que reciben idUsuario (por ejemplo crearSocioConAdmin / crearRegistro)
                } else if (arg instanceof Long idUsuario) {
                    Optional<Usuario> usuarioOpt = usuarioRepository.findById(idUsuario);
                    if (usuarioOpt.isPresent()) {
                        idUsuarioAuditoria = (int) usuarioOpt.get().getId();
                        break;
                    }
                }
            }
        }

        // Seteamos siempre el id que hayamos podido resolver
        aud.setIdUsuario(idUsuarioAuditoria);

        // Tabla afectada (basada en el nombre del service)
        aud.setTablaAfectada(determinarTabla(joinPoint));

        // Guardar auditoría
        audUsuarioRepository.save(aud);
    }

    private String determinarOperacion(String nombreMetodo) {
        if (nombreMetodo.startsWith("crear")
                || nombreMetodo.startsWith("create")
                || nombreMetodo.startsWith("agregar")) {
            return "CREAR";
        }
        if (nombreMetodo.startsWith("actualizar")
                || nombreMetodo.startsWith("modificar")
                || nombreMetodo.startsWith("update")) {
            return "ACTUALIZAR";
        }
        if (nombreMetodo.startsWith("delete")
                || nombreMetodo.startsWith("eliminar")) {
            return "ELIMINAR";
        }
        if (nombreMetodo.startsWith("listar")) {
            return "LISTAR";
        }
        return "OTRA";
    }

    private String determinarTabla(JoinPoint joinPoint) {
        // Nombre de la clase service -> "UsuarioService" -> "usuario"
        String clase = joinPoint.getTarget().getClass().getSimpleName().toLowerCase();
        return clase.replace("service", "");
    }

    /**
     * Devuelve el id del usuario autenticado (JWT) o 0 si no hay.
     */
    private int obtenerIdUsuario() {
        try {
            Usuario user = usuarioHeader.obtenerUsuarioHeader();
            if (user != null) {
                return (int) user.getId();
            }
        } catch (Exception e) {
            // Sin usuario autenticado (registro público, reset pass, etc.)
        }
        return 0;
    }
}
