package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.Subcomision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubcomisionesRepository extends JpaRepository<Subcomision, Integer> {
}
