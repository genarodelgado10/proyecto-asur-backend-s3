package manosunidasuy.proyectoasurs3.exceptions;

public class CorreoYaExistenteException extends RuntimeException {
    private String message;
    public CorreoYaExistenteException(){
        super("El correo introducido ya existe en el sistema");
    }
}
