package manosunidasuy.proyectoasurs3.exceptions;

public class FormatoPasswordException extends RuntimeException {
    public FormatoPasswordException(){
        super("El formato introducido de contraseña es erróneo");
    }
}
