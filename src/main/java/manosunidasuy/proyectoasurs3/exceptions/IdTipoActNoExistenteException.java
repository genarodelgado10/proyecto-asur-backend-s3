package manosunidasuy.proyectoasurs3.exceptions;

public class IdTipoActNoExistenteException extends RuntimeException {
    public IdTipoActNoExistenteException() {
        super("El ID de tipo de actividad introducido no esta ingresado en el sistema");
    }
}
