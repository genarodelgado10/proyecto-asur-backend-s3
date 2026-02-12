// src/main/java/manosunidasuy/proyectoasurs3/validaciones/EspacioValidar.java
package manosunidasuy.proyectoasurs3.validaciones;

import manosunidasuy.proyectoasurs3.exceptions.EspacioPreciosException;

import java.math.BigDecimal;

public class EspacioValidar {
    public static void validarPreciosSocioNoSocio(BigDecimal precioNoSocio, BigDecimal precioSocio) {
        if (precioNoSocio == null || precioSocio == null) {
            throw new EspacioPreciosException("Ambos precios (socio y no socio) son obligatorios.");
        }

        if (precioNoSocio.compareTo(BigDecimal.ZERO) <= 0
                || precioSocio.compareTo(BigDecimal.ZERO) < 0) {
            throw new EspacioPreciosException("El precio para no socio debe ser mayor que cero y el precio para socio no puede ser negativo.");
        }

        if (precioNoSocio.compareTo(precioSocio) <= 0) {
            throw new EspacioPreciosException(String.format(
                    "El precio para no socio (%s) debe ser mayor que el precio para socio (%s).",
                    precioNoSocio, precioSocio
            ));
        }
    }
}
