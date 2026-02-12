package manosunidasuy.proyectoasurs3.validaciones;

public class CedulaValidar {

    public static boolean verificarDigitoVerificador (int cedula){
        String cedulaString = Integer.toString(cedula);
        int digitoVerificador = cedula % 10;
        int[] cedulaSeparada = new int[8];
        for (int i = 0; i < cedulaString.length(); i++) {
            cedulaSeparada[i] = Character.getNumericValue(cedulaString.charAt(i));
        }
        int m = (cedulaSeparada[0] * 2) + (cedulaSeparada[1] * 9) + (cedulaSeparada[2] * 8) + (cedulaSeparada[3] * 7) + (cedulaSeparada[4] * 6) + (cedulaSeparada[5] * 3) + (cedulaSeparada[6] * 4);
        int h = (10 - (m % 10)) % 10;
        return h == digitoVerificador;
    }
}

