package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CiudadRepository extends JpaRepository<Ciudad, Integer> {
}
