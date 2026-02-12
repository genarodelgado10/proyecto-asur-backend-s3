package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.model.AccesoFuncionalidad;
import manosunidasuy.proyectoasurs3.model.AccesoFuncionalidad.AccesoFuncionalidadId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccesoFuncionalidadRepository extends JpaRepository<AccesoFuncionalidad, AccesoFuncionalidadId> {

    boolean existsById(AccesoFuncionalidadId id);

    void deleteById(AccesoFuncionalidadId id);
}
