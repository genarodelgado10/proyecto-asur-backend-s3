package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.AudUsuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AudUsuarioRepository extends JpaRepository<AudUsuario, Integer> {
    Page<AudUsuario> findAll(Pageable pageable);
    Page<AudUsuario> findByIdUsuario(Integer idUsuario,Pageable pageable);

}
