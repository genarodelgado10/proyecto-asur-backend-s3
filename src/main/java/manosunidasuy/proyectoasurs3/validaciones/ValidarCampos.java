package manosunidasuy.proyectoasurs3.validaciones;

import jakarta.validation.constraints.NotBlank;
import manosunidasuy.proyectoasurs3.exceptions.CampoNuloException;

import java.lang.reflect.Field;

public class ValidarCampos {

    public static String validarCampos(Object dto){

            Field[] campos = dto.getClass().getDeclaredFields();
            for(Field campo : campos){
                if(!campo.isAnnotationPresent(NotBlank.class)){
                    continue;
                }
                campo.setAccessible(true);
                try{
                Object valor = campo.get(dto);
                if(valor == null){
                    return campo.getName();
                }
                if(valor instanceof String && ((String) valor).isBlank()){
                    return campo.getName();
                }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Error accediendo al campo: " + campo.getName());
                }
            }
            return null;
    }
}
