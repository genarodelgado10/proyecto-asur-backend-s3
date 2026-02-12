package manosunidasuy.proyectoasurs3.exceptions;

public class UsuarioNoEsSocioException extends RuntimeException {
    public UsuarioNoEsSocioException() {
        super("El usuario no es de tipo SOCIO.");
    }
}

