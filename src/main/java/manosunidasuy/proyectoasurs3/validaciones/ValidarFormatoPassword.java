package manosunidasuy.proyectoasurs3.validaciones;

import manosunidasuy.proyectoasurs3.exceptions.FormatoPasswordException;

import java.lang.reflect.Field;

public class ValidarFormatoPassword {
    public static boolean validarPassword(Object dto){
        Field[] campos = dto.getClass().getDeclaredFields();
        for(Field campo : campos){
            if(!campo.isAnnotationPresent(ValidarPassword.class)){
                continue;
            }
            campo.setAccessible(true);
            try{
                Object valor = campo.get(dto);
                if(valor instanceof String && !((String) valor).matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*\\W).+$")){
                    return false;
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        return true;
    }
}
