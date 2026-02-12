package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.Actividad;
import manosunidasuy.proyectoasurs3.model.InscripcionActividad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface InsActividadRepository extends JpaRepository <InscripcionActividad, InscripcionActividad.usuarioActividadIdPK> {
    boolean existsById_IdUsuarioAndId_IdActividad(Long idUsuario, Long idActividad);
    List<InscripcionActividad> findByUsuarioIdAndActividad_FechaActividad(Long idUsuario, LocalDate fecha);
    List<InscripcionActividad> findById_IdUsuario(Long idUsuario);

    InscripcionActividad findByUsuarioIdAndId_IdActividad(long usuarioId, Long idIdActividad);

    boolean existsById_IdUsuarioAndId_IdActividad_AndInsCancelada(Long usuarioId, Long actividadId, boolean b);
    int countByInsCancelada(Boolean estado);
}
