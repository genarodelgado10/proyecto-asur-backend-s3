package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartamentoRepository extends JpaRepository<Departamento, Integer> {
}
