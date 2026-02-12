package manosunidasuy.proyectoasurs3.exceptions;

public class IdUsuarioNoExistenteException extends RuntimeException {
    public IdUsuarioNoExistenteException() {
        super("ID de usuario introducida inexistente");
    }
}
