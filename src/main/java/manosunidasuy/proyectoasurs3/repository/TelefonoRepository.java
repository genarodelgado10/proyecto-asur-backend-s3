package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.Telefono;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TelefonoRepository extends JpaRepository<Telefono, Telefono.TelefonoId> {
    List<Telefono> findByIdIdUsuario(Integer idUsuario);
    Page<Telefono> findByIdIdUsuario(Integer idUsuario, Pageable pageable);
    Page<Telefono> findAll(Pageable pageable);

}