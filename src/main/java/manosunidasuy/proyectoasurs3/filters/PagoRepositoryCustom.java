package manosunidasuy.proyectoasurs3.filters;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.model.Pago;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PagoRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    public List<Pago> buscarPorFiltros(Long idUsuario, LocalDate desde, LocalDate hasta,
                                       TipoCobro formaCobro, Boolean tieneActividad,
                                       Boolean tieneReserva, Boolean cuota, int pageNumber, int pageSize) {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Pago> query = cb.createQuery(Pago.class);
        Root<Pago> root = query.from(Pago.class);

        List<Predicate> condiciones = new ArrayList<>();

        if (idUsuario != null) {
            condiciones.add(cb.equal(root.get("usuario").get("id"), idUsuario));
        }
        if (desde != null) {
            condiciones.add(cb.greaterThanOrEqualTo(root.get("fechaCobro"), desde));
        }
        if (hasta != null) {
            condiciones.add(cb.lessThanOrEqualTo(root.get("fechaCobro"), hasta));
        }
        if (formaCobro != null) {
            condiciones.add(cb.equal(root.get("formaCobro"), formaCobro));
        }
        if (Boolean.TRUE.equals(tieneActividad)) {
            condiciones.add(cb.isNotNull(root.get("actividad")));
        }
        if (Boolean.TRUE.equals(tieneReserva)) {
            condiciones.add(cb.isNotNull(root.get("reserva")));
        }
        if (cuota != null) {
            condiciones.add(cb.equal(root.get("cuota"), cuota));
        }

        query.select(root).where(cb.and(condiciones.toArray(new Predicate[0])));
        return em.createQuery(query)
                .setFirstResult(pageNumber * pageSize)
                .setMaxResults(pageSize)
                .getResultList();
    }
}
