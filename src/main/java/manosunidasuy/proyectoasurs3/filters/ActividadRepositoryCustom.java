package manosunidasuy.proyectoasurs3.filters;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import manosunidasuy.proyectoasurs3.model.Actividad;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ActividadRepositoryCustom {
    @PersistenceContext
    private EntityManager entityManager;

    public List<Actividad> filterActividades(String nombreActividad, Integer idTipoActividad,
                                             LocalDate fecha, Integer costo, Boolean estado,Boolean inscripcion, int pageNumber, int pageSize) {
        CriteriaBuilder criteria = entityManager.getCriteriaBuilder();
        CriteriaQuery<Actividad> query = criteria.createQuery(Actividad.class);
        Root<Actividad> root = query.from(Actividad.class);

        List<Predicate> filtros = new ArrayList<>();

        if (nombreActividad != null) {
            filtros.add(criteria.like(criteria.lower(root.get("nombre")), "%" + nombreActividad.toLowerCase() + "%"));
        }
        if (idTipoActividad != null) {
            filtros.add(criteria.equal(root.get("tipoActividad").get("id"), idTipoActividad));
        }
        if (fecha != null) {
            filtros.add(criteria.greaterThanOrEqualTo(root.get("fechaActividad"), fecha));
        }
        if (inscripcion != null){
            filtros.add(criteria.equal(root.get("inscripcion"), inscripcion));
        }
        if (estado != null) {
            filtros.add(criteria.equal(root.get("estado"), estado));
        }
        if (costo != null){
            if (costo < 0) {
                throw new IllegalArgumentException("El costo no puede ser menor a 0");
            }
            filtros.add(criteria.lessThanOrEqualTo(root.get("costo"), costo));
        }

        query.select(root).where(criteria.and(filtros.toArray(new Predicate[0])));
        return entityManager.createQuery(query)
                .setFirstResult(pageNumber * pageSize)
                .setMaxResults(pageSize)
                .getResultList();    }
}
