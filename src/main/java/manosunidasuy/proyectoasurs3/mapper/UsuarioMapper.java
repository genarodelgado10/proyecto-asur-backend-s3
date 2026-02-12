package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.usuario.*;
import manosunidasuy.proyectoasurs3.dto.usuario.admin.UsuarioModificarAdminRq;
import manosunidasuy.proyectoasurs3.dto.usuario.admin.UsuarioResponseAdmin;
import manosunidasuy.proyectoasurs3.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    // Capturo la entrada de datos del Request y creo un usuario y lo devuelvo
    public Usuario requestAUsuario(UsuarioRequestDTO dto){
        Usuario usuario = new Usuario();
        usuario.setPriNombre(dto.getPriNombre());
        usuario.setSegNombre(dto.getSegNombre());
        usuario.setPriApellido(dto.getPriApellido());
        usuario.setSegApellido(dto.getSegApellido());
        usuario.setTipoDocumento(dto.getTipoDocumento());
        usuario.setDocumento(dto.getDocumento());
        usuario.setFechaNacimiento(dto.getFechaNacimiento());
        usuario.setId_pais(dto.getId_pais());
        usuario.setId_departamento(dto.getId_departamento());
        usuario.setId_ciudad(dto.getId_ciudad());
        usuario.setCalle(dto.getCalle());
        usuario.setNroPuerta(dto.getNroPuerta());
        usuario.setCodPostal(dto.getCodPostal());
        usuario.setTipoUsuario(dto.getTipoUsuario());
        usuario.setCorreo(dto.getCorreo());
        usuario.setPassword(dto.getPassword());
        return usuario;
    }

    // El usuario introducido: escondo datos sensibles y devuelvo los importantes
    public UsuarioResponseDTO usuarioADTO(Usuario user){
        UsuarioResponseDTO dto = new UsuarioResponseDTO();


        dto.setIdUsuario(user.getId());

        dto.setPriNombre(user.getPriNombre());
        dto.setSegNombre(user.getSegNombre());
        dto.setPriApellido(user.getPriApellido());
        dto.setSegApellido(user.getSegApellido());
        dto.setFechaNacimiento(user.getFechaNacimiento());
        dto.setTipoUsuario(user.getTipoUsuario());
        dto.setTipoDocumento(user.getTipoDocumento());
        dto.setDocumento(user.getDocumento());
        dto.setCorreo(user.getCorreo());
        dto.setEstado(user.isEstado());
        dto.setId_pais(user.getId_pais());
        dto.setId_departamento(user.getId_departamento());
        dto.setId_ciudad(user.getId_ciudad());
        dto.setCalle(user.getCalle());
        dto.setNroPuerta(user.getNroPuerta());
        dto.setCodPostal(user.getCodPostal());
        return dto;
    }

    public UsuarioResponseAdmin usuarioAAdminDTO(Usuario user){
        UsuarioResponseAdmin dto = new UsuarioResponseAdmin();
        dto.setId(user.getId());
        dto.setPriNombre(user.getPriNombre());
        dto.setSegNombre(user.getSegNombre());
        dto.setPriApellido(user.getPriApellido());
        dto.setSegApellido(user.getSegApellido());
        dto.setTipoDocumento(user.getTipoDocumento());
        dto.setDocumento(user.getDocumento());
        dto.setFechaNacimiento(user.getFechaNacimiento());
        dto.setTipoUsuario(user.getTipoUsuario());
        dto.setCorreo(user.getCorreo());
        dto.setEstado(user.isEstado());

        // Se agrega para dar funcionamiento a listado
        dto.setId_pais(user.getId_pais());
        dto.setId_departamento(user.getId_departamento());
        dto.setId_ciudad(user.getId_ciudad());
        dto.setCalle(user.getCalle());
        dto.setNroPuerta(user.getNroPuerta());
        dto.setCodPostal(user.getCodPostal());

        return dto;
    }

    public Usuario requestAUsuarioUpdate(UsuarioRequestUpdate dto){
        Usuario usuario = new Usuario();
        usuario.setPriNombre(dto.getPriNombre());
        usuario.setSegNombre(dto.getSegNombre());
        usuario.setPriApellido(dto.getPriApellido());
        usuario.setSegApellido(dto.getSegApellido());
        usuario.setFechaNacimiento(dto.getFechaNacimiento());
        usuario.setId_pais(dto.getId_pais());
        usuario.setId_departamento(dto.getId_departamento());
        usuario.setId_ciudad(dto.getId_ciudad());
        usuario.setCalle(dto.getCalle());
        usuario.setNroPuerta(dto.getNroPuerta());
        usuario.setCodPostal(dto.getCodPostal());
        usuario.setPassword(dto.getPassword());
        return usuario;
    }

    public UsuarioResponseUpdate usuarioADTOUpdate(Usuario user){
        UsuarioResponseUpdate dto = new UsuarioResponseUpdate();
        dto.setPriNombre(user.getPriNombre());
        dto.setSegNombre(user.getSegNombre());
        dto.setPriApellido(user.getPriApellido());
        dto.setSegApellido(user.getSegApellido());
        dto.setFechaNacimiento(user.getFechaNacimiento());
        dto.setTipoUsuario(user.getTipoUsuario());
        dto.setId_pais(user.getId_pais());
        dto.setId_departamento(user.getId_departamento());
        return dto;
    }

    public UsuarioEstadoResponse usuarioAEstadoResp(Usuario user){
        UsuarioEstadoResponse usuarioEstadoResponse = new UsuarioEstadoResponse();
        usuarioEstadoResponse.setId(user.getId());
        usuarioEstadoResponse.setEstado(user.isEstado());
        return usuarioEstadoResponse;
    }

    public void modificarDatosRequest(Usuario user, UsuarioModificarRequest dto) {
        user.setPriNombre(dto.getPriNombre());
        user.setSegNombre(dto.getSegNombre());
        user.setPriApellido(dto.getPriApellido());
        user.setSegApellido(dto.getSegApellido());
        user.setFechaNacimiento(dto.getFechaNacimiento());
        user.setId_pais(dto.getId_pais());
        user.setId_departamento(dto.getId_departamento());
        user.setId_ciudad(dto.getId_ciudad());
        user.setCalle(dto.getCalle());
        user.setNroPuerta(dto.getNroPuerta());
        user.setCodPostal(dto.getCodPostal());
    }

    public void modificarDatosAdminRequest(Usuario user, UsuarioModificarAdminRq dto) {
        user.setPriNombre(dto.getPriNombre());
        user.setSegNombre(dto.getSegNombre());
        user.setPriApellido(dto.getPriApellido());
        user.setSegApellido(dto.getSegApellido());
        user.setFechaNacimiento(dto.getFechaNacimiento());
        user.setId_pais(dto.getId_pais());
        user.setId_departamento(dto.getId_departamento());
        user.setId_ciudad(dto.getId_ciudad());
        user.setCalle(dto.getCalle());
        user.setNroPuerta(dto.getNroPuerta());
        user.setCodPostal(dto.getCodPostal());
        user.setTipoUsuario(dto.getTipoUsuario());

    }


    public UsuarioModificarResponse usuarioAModificarResponse(Usuario user) {
        UsuarioModificarResponse dto = new UsuarioModificarResponse();
        dto.setPriNombre(user.getPriNombre());
        dto.setSegNombre(user.getSegNombre());
        dto.setPriApellido(user.getPriApellido());
        dto.setSegApellido(user.getSegApellido());
        dto.setFechaNacimiento(user.getFechaNacimiento());
        dto.setId_pais(user.getId_pais());
        dto.setId_departamento(user.getId_departamento());
        dto.setId_ciudad(user.getId_ciudad());
        dto.setNroPuerta(user.getNroPuerta());
        dto.setCodPostal(user.getCodPostal());
        return dto;
    }

}
