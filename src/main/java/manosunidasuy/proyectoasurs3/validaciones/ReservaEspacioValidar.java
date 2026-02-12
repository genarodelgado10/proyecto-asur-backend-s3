package manosunidasuy.proyectoasurs3.validaciones;

import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.exceptions.ReservaExistenteException;
import manosunidasuy.proyectoasurs3.exceptions.ReservaFechaException;
import manosunidasuy.proyectoasurs3.exceptions.ReservaImporteException;
import manosunidasuy.proyectoasurs3.exceptions.ReservaNoActivaException;
import manosunidasuy.proyectoasurs3.model.Espacio;
import manosunidasuy.proyectoasurs3.model.ReservaEspacio;
import manosunidasuy.proyectoasurs3.model.Usuario;
import manosunidasuy.proyectoasurs3.repository.ReservaEspacioRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class ReservaEspacioValidar {
    public static void validarNoDuplicado(
            ReservaEspacioRepository repo,
            Espacio espacio,
            LocalDate fecha,
            LocalTime hora,
            int duracion) {

        if (repo.existsDuplicated(espacio, fecha, hora, duracion)) {
            throw new ReservaExistenteException(String.format("Ya existe una reserva para el espacio %s el %s a las %s durante %d horas",
                    espacio.getNombre(), fecha, hora, duracion));
        }
    }


    public static void validarSolapamiento(
            ReservaEspacioRepository repo,
            Espacio espacio,
            LocalDate fecha,
            LocalTime horaInicio,
            int duracion) {

        // Reservas de ese espacio en esa fecha
        List<ReservaEspacio> existentes =
                repo.findByEspacioAndFecha(espacio, fecha);

        LocalDateTime inicioNuevo = LocalDateTime.of(fecha, horaInicio);
        LocalDateTime finNuevo    = inicioNuevo.plusHours(duracion);

        for (ReservaEspacio ex : existentes) {
            LocalDateTime inicioExist = LocalDateTime.of(
                    ex.getFecha_reserva(),
                    ex.getHora_reserva()
            );
            LocalDateTime finExist = inicioExist.plusHours(ex.getDuracion());

            boolean solapan =
                    inicioNuevo.isBefore(finExist) &&
                            finNuevo.isAfter(inicioExist);

            if (solapan) {
                throw new ReservaExistenteException(String.format(
                        "Solapamiento: el espacio “%s” ya está reservado el %s de %s a %s",
                        espacio.getNombre(),
                        ex.getFecha_reserva(),
                        ex.getHora_reserva(),
                        finExist.toLocalTime()
                ));
            }
        }
    }

    //Si el espacio no esta en estado true, no se podra reservar el espacio.
    public static void validarEspacioActivo(Espacio espacio) {
        if (!Boolean.TRUE.equals(espacio.getEstado())) {
            throw new ReservaNoActivaException(String.format("El espacio “%s” no está disponible para reserva.", espacio.getNombre()));
        }
    }

    //Valida que la fecha sea futura para evitar que se ingrese una fecha pasada.
    public static void validarFechaFutura(LocalDate fechaReserva) {
        LocalDate hoy = LocalDate.now();
        if (!fechaReserva.isAfter(hoy)) {
            throw new ReservaFechaException(String.format("La fecha de reserva (%s) debe ser posterior a hoy (%s).",
                    fechaReserva, hoy));
        }
    }


    //Calcula el costo total de la actividad dependiendo del precio base por hora del socio  o no socio  *  duracion en horas de la actividad.
    public static BigDecimal calcularCostoActividad(
            Usuario usuario,
            Espacio espacio,
            int duracion
    ) {

        boolean esSocio = usuario.getTipoUsuario() == TipoUsuario.SOCIO;

        BigDecimal precioHora = esSocio
                ? espacio.getPrecio_socio()
                : espacio.getPrecio_no_socio();
        if(duracion <= 0){
            throw new ReservaImporteException("La duracion no puede ser 0 o negativa");
        }
        return precioHora.multiply(BigDecimal.valueOf(duracion));
    }


    // La seña debe ser de un minimo del 20% del costo de la actividad.
    public static void validarImpAPagarMinimo(BigDecimal impAPagar, BigDecimal costoTotal) {
        BigDecimal minimo = costoTotal.multiply(BigDecimal.valueOf(0.2));
        if (impAPagar.compareTo(minimo) < 0) {
            throw new ReservaImporteException(String.format("La seña debe ser al menos el 20%% del costo (mínimo %s)", minimo));
        }
    }


    //Valida que el importe pagado no exceda el costo total de la actividad.

    public static void validarImpPagadoMaximo(BigDecimal impPagado, BigDecimal costoTotal) {
        if (impPagado.compareTo(costoTotal) > 0) {
            throw new ReservaImporteException(String.format(
                    "El importe pagado (%s) no puede ser mayor al importe a pagar (%s).",
                    impPagado, costoTotal
            ));
        }
    }

//SI la reserva tiene saldo pendiente 0 se confirma la fecha y hora de la reserva y se le asignan a la reserva del espacio.
    public static void asignarConfirmacionSiPagadoCompleto(ReservaEspacio reserva) {
        if (reserva.getImp_pagado().compareTo(reserva.getImp_a_pagar()) == 0) {
            reserva.setConf_reserva(LocalDate.now());
            reserva.setHora_conf_reserva(LocalTime.now());
        }

    }


    public static void validarImpPagadoNoNegativo(BigDecimal impPagado) {
        if (impPagado.compareTo(BigDecimal.ZERO) < 0) {
            throw new ReservaImporteException(String.format("El importe pagado (%s) no puede ser negativo.", impPagado));
        }
    }

    public static void validarCapacidad(
            Espacio espacio,
            int cantidadPersonas
    ) {
        if (cantidadPersonas <= 0) {
            throw new ReservaExistenteException("La cantidad de personas debe ser mayor a 0.");
        }

        if (cantidadPersonas > espacio.getCapacidad()) {
            throw new ReservaExistenteException(String.format(
                    "La cantidad de personas (%d) supera la capacidad del espacio (%d).",
                    cantidadPersonas,
                    espacio.getCapacidad()
            ));
        }
    }

}



