package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.Funcionalidad;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionalidadRepository extends JpaRepository<Funcionalidad, Integer> {

    Page<Funcionalidad> findAll(Pageable pageable);

    Page<Funcionalidad> findByEstado(Boolean estado, Pageable pageable);

    boolean existsByNombre(String nombre);
}
