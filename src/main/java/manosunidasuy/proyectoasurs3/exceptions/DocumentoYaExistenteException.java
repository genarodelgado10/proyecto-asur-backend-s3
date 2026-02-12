package manosunidasuy.proyectoasurs3.exceptions;

public class DocumentoYaExistenteException extends RuntimeException{
    public DocumentoYaExistenteException(){
        super("El documento introducido ya existe en el sistema");
    }
}
