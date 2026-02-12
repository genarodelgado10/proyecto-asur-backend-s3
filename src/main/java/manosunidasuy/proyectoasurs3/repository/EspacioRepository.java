package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.Espacio;
import manosunidasuy.proyectoasurs3.model.Perfil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EspacioRepository extends JpaRepository<Espacio, Integer> {
    Page<Espacio> findByEstado(Boolean estado, Pageable pageable);
    List<Espacio> findByEstadoTrueOrderByNombreAsc();

    int countByEstado(Boolean estado);
}
