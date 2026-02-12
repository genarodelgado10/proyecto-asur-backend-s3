package manosunidasuy.proyectoasurs3.filters;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import manosunidasuy.proyectoasurs3.model.AudUsuario;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AudUsuarioRepositoryCustom {
    @PersistenceContext
    private EntityManager entityManager;

    public List<AudUsuario> buscarPorFiltros(LocalDateTime desde, LocalDateTime hasta, Integer idUsuario, String operacion){
        CriteriaBuilder criteria = entityManager.getCriteriaBuilder();
        CriteriaQuery<AudUsuario> query = criteria.createQuery(AudUsuario.class);
        Root<AudUsuario> root = query.from(AudUsuario.class);

        List<Predicate> filtros = new ArrayList<>();

        if(desde != null){
            filtros.add(criteria.greaterThanOrEqualTo(root.get("fechaHora"), desde));
        }
        if(hasta != null){
            filtros.add(criteria.lessThanOrEqualTo(root.get("fechaHora"), hasta));
        }
        if(idUsuario != null){
            filtros.add(criteria.equal(root.get("idUsuario"), idUsuario));
        }
        if(operacion != null && !operacion.isBlank()){
            filtros.add(criteria.like(criteria.lower(root.get("operacion")),"%" + operacion.toLowerCase() + "%"));
        }

        query.select(root).where(criteria.and(filtros.toArray(new Predicate[0])));

        return entityManager.createQuery(query).getResultList();
    }
}
