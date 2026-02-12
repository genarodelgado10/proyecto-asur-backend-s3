package manosunidasuy.proyectoasurs3.validaciones;

import manosunidasuy.proyectoasurs3.exceptions.DuracionException;
import manosunidasuy.proyectoasurs3.exceptions.FechaInscripcionException;
import manosunidasuy.proyectoasurs3.exceptions.InscripcionException;
import manosunidasuy.proyectoasurs3.exceptions.UsuarioInscriptoException;
import manosunidasuy.proyectoasurs3.model.Actividad;
import manosunidasuy.proyectoasurs3.model.InscripcionActividad;
import manosunidasuy.proyectoasurs3.repository.InsActividadRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class InsActividadValidar {
    // No inscribir a actividad pasada
    public static void validarActividadNoPasada(Actividad actividad) {
        if (actividad.getFechaActividad().isBefore(LocalDate.now())) {
            throw new FechaInscripcionException("No se puede inscribir a una actividad que ya ocurrió.");
        }
    }
    // No inscribir usuario dos veces en misma actividad
    public static void validarInscripcionDuplicada(Long usuarioId, Long actividadId, InsActividadRepository repo) {
        if (repo.existsById_IdUsuarioAndId_IdActividad_AndInsCancelada(usuarioId, actividadId, false)) {
            throw new UsuarioInscriptoException("El usuario ya está inscripto en esta actividad.");
        }
    }
    // No superponer actividades en fecha y horario
    public static void validarNoSuperposicion(Actividad actividad, Long usuarioId, InsActividadRepository repo) {
        LocalDate fecha = actividad.getFechaActividad();
        LocalTime inicio = actividad.getHoraActividad();
        Integer duracion = actividad.getDuracion();

        if (duracion == null || duracion <= 0) {
            throw new DuracionException("La duración de la actividad debe ser un valor positivo en minutos.");
        }

        LocalTime fin = inicio.plusMinutes(duracion);
        List<InscripcionActividad> inscripcionesEnFecha = repo.findByUsuarioIdAndActividad_FechaActividad(usuarioId, fecha);

        for (InscripcionActividad insc : inscripcionesEnFecha) {
            Actividad otraActividad = insc.getActividad();
            LocalTime inicioOtra = otraActividad.getHoraActividad();
            LocalTime finOtra = inicioOtra.plusMinutes(otraActividad.getDuracion());

            boolean seSuperpone = !(fin.isBefore(inicioOtra) || inicio.isAfter(finOtra)) && !insc.getInsCancelada();
            if (seSuperpone) {
                throw new UsuarioInscriptoException("Ya estás inscripto a otra actividad que se superpone en horario.");
            }
        }
    }
    // La actividad requiere inscripción
    public static void validarRequiereInscripcion(Actividad actividad) {
        if (Boolean.FALSE.equals(actividad.getInscripcion())) {
            throw new InscripcionException("Esta actividad no requiere inscripción.");
        }
    }
    // La actividad esta inactiva
    public static void validarActividadActiva(Actividad actividad) {
        if (actividad.getEstado() == null || !actividad.getEstado()) {
            throw new InscripcionException("La actividad no está activa para inscripciones.");
        }
    }
    // No inscribirse fuera del rango de inscripcion
    public static void validarFechasInscripcion(Actividad actividad) {
        LocalDate hoy = LocalDate.now();
        LocalDate inicio = actividad.getFechaInscripcion();
        LocalDate fin = actividad.getFechaActividad();

        if (inicio != null && hoy.isBefore(inicio)) {
            throw new FechaInscripcionException("La inscripción aún no ha comenzado para esta actividad.");
        }

        if (fin != null && hoy.isAfter(fin)) {
            throw new FechaInscripcionException("El período de inscripción ya finalizó para esta actividad.");
        }
    }
    // No se puede cancelar una inscripcion de una actividad pasada
    public static void validarCancelacionActividadPasada(InscripcionActividad inscripcion) {
        Actividad actividad = inscripcion.getActividad();
        if (actividad.getFechaActividad().isBefore(LocalDate.now())) {
            throw new InscripcionException("No se puede cancelar la inscripción a una actividad que ya ocurrió.");
        }
    }
    // No se puede cancelar una inscripcion que ya fue cancelada
    public static void validarInscripcionNoYaCancelada(InscripcionActividad inscripcion) {
        if (Boolean.TRUE.equals(inscripcion.getInsCancelada())) {
            throw new InscripcionException("La inscripción ya se encuentra cancelada.");
        }
    }

}

