package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.Actividad;
import manosunidasuy.proyectoasurs3.model.Espacio;
import manosunidasuy.proyectoasurs3.model.TipoActividad;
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
public interface ActividadRepository extends JpaRepository<Actividad, Long> {
    Page<Actividad> findActividadByEstado(Boolean estado, Pageable pageable);
    Page<Actividad> findActividadByTipoActividad(TipoActividad tipoActividad, Pageable pageable);
    Page<Actividad> findActividadByFechaActividad(LocalDate fecha, Pageable pageable);
    Page<Actividad> findActividadByCosto(Integer costo, Pageable pageable);

    List<Actividad> findByNombreContainingIgnoreCase(String nombre);

    //Query nativa que permite verificar si existe una actividad para un espacio.
    @Query("""
      SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END
        FROM Actividad a
       WHERE a.espacio = :espacio
         AND a.fechaInscripcion <= :fecha
    """)
    boolean existeActividadConInscripcionIniciada(
            @Param("espacio") Espacio espacio,
            @Param("fecha") LocalDate fecha
    );

    boolean existsByNombreAndFechaActividadAndEspacio_Id(String nombre, LocalDate fecha, Integer idEspacio);
    List<Actividad> findByFechaActividadAndEspacio_Id(LocalDate fechaActividad, Integer idEspacio);
    int countActividadByEstado(Boolean estado);
    int countActividadByFechaActividadAfter(LocalDate fecha);
    int countActividadByFechaActividadBefore(LocalDate fecha);
    List<Actividad> findByFechaActividadBefore(LocalDate fecha);
}

