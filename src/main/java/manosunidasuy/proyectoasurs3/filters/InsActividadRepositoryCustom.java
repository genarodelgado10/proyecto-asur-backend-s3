package manosunidasuy.proyectoasurs3.filters;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import manosunidasuy.proyectoasurs3.model.Actividad;
import manosunidasuy.proyectoasurs3.model.InscripcionActividad;
import manosunidasuy.proyectoasurs3.model.TipoActividad;
import manosunidasuy.proyectoasurs3.repository.ActividadRepository;
import manosunidasuy.proyectoasurs3.repository.TipoActividadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class InsActividadRepositoryCustom {
    @PersistenceContext
    private EntityManager entityManager;
    @Autowired
    ActividadRepository actividadRepository;
    @Autowired
    TipoActividadRepository tipoActividadRepository;

    public List<InscripcionActividad> filtrarInscripciones(LocalDate fechaInicio, LocalDate fechaFin, Boolean cancelacion,
                                                           String nombreActividad, String tipoActividadNombre, Pageable pageable) {
        CriteriaBuilder criteria = entityManager.getCriteriaBuilder();
        CriteriaQuery<InscripcionActividad> query = criteria.createQuery(InscripcionActividad.class);
        Root<InscripcionActividad> root = query.from(InscripcionActividad.class);

        var actividadJoin = root.join("actividad");
        var filtros = new ArrayList<Predicate>();

        // Filtro por fecha
        if (fechaInicio != null && fechaFin != null) {
            filtros.add(criteria.between(
                    root.get("fechaInscripcion"),
                    Timestamp.valueOf(fechaInicio.atStartOfDay()),
                    Timestamp.valueOf(fechaFin.atTime(23, 59, 59))
            ));
        } else if (fechaInicio != null) {
            filtros.add(criteria.greaterThanOrEqualTo(
                    root.get("fechaInscripcion"),
                    Timestamp.valueOf(fechaInicio.atStartOfDay())
            ));
        } else if (fechaFin != null) {
            filtros.add(criteria.lessThanOrEqualTo(
                    root.get("fechaInscripcion"),
                    Timestamp.valueOf(fechaFin.atTime(23, 59, 59))
            ));
        }
        // Filtro por cancelación
        if (cancelacion != null) {
            filtros.add(criteria.equal(root.get("insCancelada"), cancelacion));
        }
        // Filtro por nombre de actividad
        if (nombreActividad != null && !nombreActividad.isBlank()) {
            List<Actividad> actividades = actividadRepository.findByNombreContainingIgnoreCase(nombreActividad);
            List<Long> idsActividad = actividades.stream()
                    .map(Actividad::getId)
                    .toList();
            if (!idsActividad.isEmpty()) {
                filtros.add(actividadJoin.get("id").in(idsActividad));
            } else {
                return List.of(); // No hay coincidencias
            }
        }
        // Filtro por tipo de actividad
        if (tipoActividadNombre != null && !tipoActividadNombre.isBlank()) {
            var tipoActividadJoin = actividadJoin.join("tipoActividad");
            List<TipoActividad> tipos = tipoActividadRepository.findByNombreContainingIgnoreCase(tipoActividadNombre);
            List<Integer> idsTipo = tipos.stream()
                    .map(TipoActividad::getId)
                    .toList();
            if (!idsTipo.isEmpty()) {
                filtros.add(tipoActividadJoin.get("id").in(idsTipo));
            } else {
                return List.of(); // No hay coincidencias
            }
        }

        query.select(root).where(criteria.and(filtros.toArray(new Predicate[0])));
        TypedQuery<InscripcionActividad> typedQuery = entityManager.createQuery(query);
        typedQuery.setFirstResult((int) pageable.getOffset());
        typedQuery.setMaxResults(pageable.getPageSize());
        return typedQuery.getResultList();
    }

}
