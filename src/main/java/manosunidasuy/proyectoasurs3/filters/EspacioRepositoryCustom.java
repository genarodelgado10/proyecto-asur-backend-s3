package manosunidasuy.proyectoasurs3.filters;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import manosunidasuy.proyectoasurs3.model.Espacio;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EspacioRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Espacio> filterEspacios(Boolean estado, String nombre, int pageNumber, int pageSize) {
        CriteriaBuilder criteria = entityManager.getCriteriaBuilder();
        CriteriaQuery<Espacio> query = criteria.createQuery(Espacio.class);
        Root<Espacio> root = query.from(Espacio.class);

        List<Predicate> filtros = new ArrayList<>();

        //filtro por estado
        if (estado != null) {
            filtros.add(criteria.equal(root.get("estado"), estado));
        }

        //filtro por nombre
        if (nombre != null && !nombre.isBlank()) {
            filtros.add(
                    criteria.like(
                            criteria.lower(root.get("nombre")),
                            "%" + nombre.toLowerCase() + "%"
                    ));
        }

        query.select(root)
                .where(criteria.and(filtros.toArray(new Predicate[0])));

        return entityManager.createQuery(query)
                .setFirstResult(pageNumber * pageSize)
                .setMaxResults(pageSize)
                .getResultList();    }
}

