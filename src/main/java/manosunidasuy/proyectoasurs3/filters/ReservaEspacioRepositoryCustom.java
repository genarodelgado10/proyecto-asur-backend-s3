package manosunidasuy.proyectoasurs3.filters;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import manosunidasuy.proyectoasurs3.model.ReservaEspacio;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ReservaEspacioRepositoryCustom {

        @PersistenceContext
        private EntityManager entityManager;

        public List<ReservaEspacio> buscarPorFiltrosReservas(
                Boolean resCancelada,
                LocalDate fechaDesde,
                LocalDate fechaHasta,
                List<Integer> espaciosIds
        ) {
            CriteriaBuilder criteria = entityManager.getCriteriaBuilder();
            CriteriaQuery<ReservaEspacio> query = criteria.createQuery(ReservaEspacio.class);
            Root<ReservaEspacio> root = query.from(ReservaEspacio.class);

            List<Predicate> filtros = new ArrayList<>();


            if (resCancelada != null) {
                filtros.add(criteria.equal(root.get("resCancelada"), resCancelada));
            }


            if (fechaDesde != null) {
                filtros.add(criteria.greaterThanOrEqualTo(root.get("fecha_reserva"), fechaDesde));
            }


            if (fechaHasta != null) {
                filtros.add(criteria.lessThanOrEqualTo(root.get("fecha_reserva"), fechaHasta));
            }


            if (espaciosIds != null && !espaciosIds.isEmpty()) {
                filtros.add(root.get("espacio").get("id").in(espaciosIds));
            }

            query.select(root).where(criteria.and(filtros.toArray(new Predicate[0])));

            return entityManager.createQuery(query).getResultList();
        }
    }

