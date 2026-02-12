package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.Socio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SocioRepository extends JpaRepository<Socio, Integer> {

    Optional<Socio> findByUsuarioId(Long idUsuario);
}

