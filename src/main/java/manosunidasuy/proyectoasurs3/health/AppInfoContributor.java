package manosunidasuy.proyectoasurs3.health;

import manosunidasuy.proyectoasurs3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

import java.lang.management.ManagementFactory;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Map;

@Component
public class AppInfoContributor implements InfoContributor {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Override
    public void contribute(Info.Builder builder) {
        builder.withDetail("app", Map.of(
                "name", "Proyecto ASUR S4",
                "version", "1.0",
                "description", "Sistema de gestion de Usuarios en ASUR"
        ));

        builder.withDetail("equipo", Map.of(
                "miembro1", "Matias Fernandez",
                "miembro2", "Victoria Rey",
                "miembro3", "Milagros Villanueva",
                "miembro4", "Genaro Delgado",
                "miembro5", "Sebastian Barboza"
        ));
        long totalUsuarios = usuarioRepository.count();
        builder.withDetail("usuarios", Map.of(
                "cantidadTotal", totalUsuarios
        ));
        try {
            builder.withDetail("servidor", Map.of(
                    "sistemaOperativo", System.getProperty("os.name"),
                    "arquitectura", System.getProperty("os.arch"),
                    "hostname", InetAddress.getLocalHost().getHostName()
            ));
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }
        builder.withDetail("runtime", Map.of(
                "javaVersion", System.getProperty("java.version"),
                "heapMaxMb", Runtime.getRuntime().maxMemory() / (1024 * 1024),
                "procesadores", Runtime.getRuntime().availableProcessors(),
                "uptimeSegundos", ManagementFactory.getRuntimeMXBean().getUptime() / 1000
        ));
        builder.withDetail("dependencias", Map.of(
                "spring-boot", "3.2.0",
                "postgresql", "42.6.0",
                "java", System.getProperty("java.version")
        ));
    }
}
