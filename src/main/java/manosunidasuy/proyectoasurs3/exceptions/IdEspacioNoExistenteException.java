package manosunidasuy.proyectoasurs3.exceptions;

public class IdEspacioNoExistenteException extends RuntimeException {
    public IdEspacioNoExistenteException(){
        super("El id de espacio introducido no existe en el sistema");
    }
}
