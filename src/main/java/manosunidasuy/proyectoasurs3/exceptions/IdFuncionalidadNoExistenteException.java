package manosunidasuy.proyectoasurs3.exceptions;

public class IdFuncionalidadNoExistenteException extends RuntimeException {
    public IdFuncionalidadNoExistenteException() {
        super("La funcionalidad indicada no existe.");
    }
}
