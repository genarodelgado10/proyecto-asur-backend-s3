package manosunidasuy.proyectoasurs3.validaciones;

import manosunidasuy.proyectoasurs3.enums.TipoCobro;
import manosunidasuy.proyectoasurs3.exceptions.*;
import manosunidasuy.proyectoasurs3.repository.ActividadRepository;

import java.time.LocalDate;
import java.time.LocalTime;

public class ActividadValidar {
    public static void validarFechasLogicas(LocalDate fechaInscripcion, LocalDate fechaActividad) {
        if (fechaInscripcion.isAfter(fechaActividad)) {
            throw new FechaInscripcionException("La fecha de inscripción no puede ser posterior a la fecha de la actividad.");
        }
    }
    public static void validarPagoSiCorresponde(int costo, TipoCobro formaPago) {
        if (costo > 0 && (formaPago == null || formaPago == TipoCobro.SIN_PAGO)) {
            throw new ActividadPagoException("Debe indicar una forma de pago si la actividad tiene costo.");
        }

        if (costo == 0 && formaPago != null && formaPago != TipoCobro.SIN_PAGO) {
            throw new ActividadPagoException("No debe especificarse forma de pago si la actividad no tiene costo.");
        }
    }
    public static void validarNombreUnicoPorFechaYEspacio(String nombre, LocalDate fecha, Integer idEspacio, ActividadRepository repo) {
        boolean existe = repo.existsByNombreAndFechaActividadAndEspacio_Id(nombre, fecha, idEspacio);
        if (existe) {
            throw new ActividadException("Ya existe una actividad con ese nombre, fecha y espacio.");
        }
    }
    public static void validarEspacioNoSuperpuesto(
            LocalDate fecha,
            LocalTime horaInicio,
            Integer duracionHoras,
            Integer idEspacio,
            ActividadRepository repo
    ) {
        if (duracionHoras == null || duracionHoras <= 0) {
            throw new DuracionException("La duración debe ser mayor a cero.");
        }

        LocalTime horaFin = horaInicio.plusHours(duracionHoras);
        var actividades = repo.findByFechaActividadAndEspacio_Id(fecha, idEspacio);

        for (var act : actividades) {
            LocalTime inicioOtra = act.getHoraActividad();
            LocalTime finOtra = inicioOtra.plusHours(act.getDuracion());

            boolean seSuperpone = !(horaFin.isBefore(inicioOtra) || horaInicio.isAfter(finOtra));
            if (seSuperpone) {
                throw new FechaActividadException("Ya hay una actividad en ese espacio que se superpone en horario.");
            }
        }
    }
    public static void validarInscripcionConsistente(Boolean inscripcion, LocalDate fechaInscripcion) {
        if (Boolean.FALSE.equals(inscripcion) && fechaInscripcion != null) {
            throw new FechaInscripcionException("No debe definirse fecha de inscripción si la actividad no requiere inscripción.");
        }
    }
    public static void validarFechaActividadNoPasada(LocalDate fechaActividad) {
        if (fechaActividad.isBefore(LocalDate.now())) {
            throw new FechaActividadException("No se puede crear una actividad con fecha pasada.");
        }
    }
    public static void validarFechaInscripcionNoPasada(LocalDate fechaInscripcion) {
        if (fechaInscripcion != null && fechaInscripcion.isBefore(LocalDate.now())) {
            throw new FechaInscripcionException("La fecha de inscripción no puede ser anterior a hoy.");
        }
    }
    public static void validaciones(String nombre, LocalDate fechaActividad, LocalDate fechaInscripcion,
            Boolean inscripcion, Integer duracionHoras, LocalTime horaInicio, Integer idEspacio,
            int costo, TipoCobro formaPago, ActividadRepository repo) {

        validarFechaActividadNoPasada(fechaActividad);
        validarInscripcionConsistente(inscripcion, fechaInscripcion);

        if (Boolean.TRUE.equals(inscripcion) && fechaInscripcion != null) {
            validarFechasLogicas(fechaInscripcion, fechaActividad);
            validarFechaInscripcionNoPasada(fechaInscripcion);
        }

        validarPagoSiCorresponde(costo, formaPago);
        validarNombreUnicoPorFechaYEspacio(nombre, fechaActividad, idEspacio, repo);
        validarEspacioNoSuperpuesto(fechaActividad, horaInicio, duracionHoras, idEspacio, repo);
    }
}
