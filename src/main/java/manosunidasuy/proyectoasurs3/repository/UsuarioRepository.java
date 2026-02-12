package manosunidasuy.proyectoasurs3.repository;

import manosunidasuy.proyectoasurs3.dto.usuario.UsuarioResponseDTO;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.enums.TipoDocumento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCorreo(String correo);

    // chequea si ya existe un correo
    boolean existsByCorreo(String correo);

    // chequea si ya existe la combinación tipoDocumento+documento
    boolean existsByTipoDocumentoAndDocumento(TipoDocumento tipoDocumento, String documento);

    Page<Usuario> findAll(Pageable pageable);
    Page<Usuario> findByEstado(Boolean estado, Pageable pageable);

    int countByTipoUsuario(TipoUsuario tipoUsuario);
    int countByEstado(Boolean estado);
}
