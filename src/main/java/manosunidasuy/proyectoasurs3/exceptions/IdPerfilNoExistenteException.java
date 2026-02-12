package manosunidasuy.proyectoasurs3.exceptions;

public class IdPerfilNoExistenteException extends RuntimeException {
    public IdPerfilNoExistenteException() {
        super("ID de perfil introducido no existe en el sistema");
    }
}
