package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.TipoActividad;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TipoActividadRepository extends JpaRepository<TipoActividad, Integer> {
    Page<TipoActividad> findByEstado(Boolean estado, Pageable pageable);
    List<TipoActividad> findByNombreContainingIgnoreCase(String nombre);

}
