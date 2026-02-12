package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.Espacio;
import manosunidasuy.proyectoasurs3.model.ReservaEspacio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ReservaEspacioRepository extends JpaRepository<ReservaEspacio, Long> {
    @Query("""
    SELECT (COUNT(r) > 0)
      FROM ReservaEspacio r
     WHERE r.espacio       = :espacio
       AND r.fecha_reserva = :fecha
       AND r.hora_reserva  = :hora
       AND r.duracion      = :duracion
""")
    boolean existsDuplicated(
            @Param("espacio")  Espacio   espacio,
            @Param("fecha")    LocalDate fecha,
            @Param("hora")     LocalTime hora,
            @Param("duracion") int       duracion
    );

    @Query("""
    SELECT r
      FROM ReservaEspacio r
     WHERE r.espacio       = :espacio
       AND r.fecha_reserva = :fecha
""")


    List<ReservaEspacio> findByEspacioAndFecha(
            @Param("espacio") Espacio   espacio,
            @Param("fecha")   LocalDate fecha
    );
    Page<ReservaEspacio> findByResCancelada(Boolean resCancelada, Pageable pageable);

        //Verifica si existe una reserva para un espacio
        boolean existsByEspacio(Espacio espacio);

    int countByResCancelada(Boolean estado);
}
