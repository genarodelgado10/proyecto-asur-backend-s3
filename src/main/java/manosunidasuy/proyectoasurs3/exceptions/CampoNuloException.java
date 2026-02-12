package manosunidasuy.proyectoasurs3.exceptions;

public class CampoNuloException extends RuntimeException{
    public CampoNuloException(String campo){
        super("El campo " + campo + " es nulo o está vacío");
    }
}
