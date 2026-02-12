package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.model.Pago;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {

    Page<Pago> findAll(Pageable pageable);

    Page<Pago> findByUsuario_Id(Long idUsuario, Pageable pageable);

    Page<Pago> findByFechaCobroBetween(LocalDate desde, LocalDate hasta, Pageable pageable);

    Page<Pago> findByFormaCobro(TipoCobro formaCobro, Pageable pageable);


    Page<Pago> findByActividad_Id(Long idActividad, Pageable pageable);

    Page<Pago> findByReserva_Id(Long idReserva, Pageable pageable);


}
