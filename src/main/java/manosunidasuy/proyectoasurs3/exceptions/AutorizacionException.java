package manosunidasuy.proyectoasurs3.exceptions;

public class AutorizacionException extends RuntimeException{
    public AutorizacionException(){
        super("Usted no tiene los permisos suficientes para acceder a esta funcionalidad");
    }
}
