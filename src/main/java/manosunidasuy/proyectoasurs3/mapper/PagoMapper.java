package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.pago.*;
import manosunidasuy.proyectoasurs3.dto.pago.admin.PagoActResResponseAdmin;
import manosunidasuy.proyectoasurs3.model.*;

public class PagoMapper {

    // Para pagos de cuota
    public static Pago toEntity(PagoCuotaRequestDTO dto, Usuario usuario) {
        return Pago.builder()
                .fechaCobro(dto.getFechaCobro())
                .monto(dto.getMonto())
                .formaCobro(dto.getFormaCobro())
                .cuota(true)
                .usuario(usuario)
                .build();
    }

    public static PagoCuotaResponseDTO toCuotaResponseDTO(Pago pago) {
        return PagoCuotaResponseDTO.builder()
                .fechaCobro(pago.getFechaCobro())
                .monto(pago.getMonto())
                .formaCobro(pago.getFormaCobro())
                .idUsuario(pago.getUsuario() != null ? pago.getUsuario().getId() : null)
                .build();
    }

    // Para pagos de actividad o reserva
    public static Pago toEntity(PagoActividadReservaRequestDTO dto, Usuario usuario, Actividad actividad, ReservaEspacio reserva) {
        return Pago.builder()
                .fechaCobro(dto.getFechaCobro())
                .monto(dto.getMonto())
                .formaCobro(dto.getFormaCobro())
                .cuota(false)
                .usuario(usuario)
                .actividad(actividad)
                .reserva(reserva)
                .build();
    }

    public static PagoActResResponseAdmin pagoAAdminDTO(Pago pago){
        return PagoActResResponseAdmin.builder()
                .tipoCobro(pago.getFormaCobro())
                .id(pago.getId())
                .cuota(pago.getCuota())
                .monto(pago.getMonto())
                .idUsuario(pago.getUsuario() != null ? pago.getUsuario().getId() : null)
                .idActividad(pago.getActividad() != null ? pago.getActividad().getId() : null)
                .idReserva(pago.getReserva() != null ? pago.getReserva().getId() : null)
                .fechaCobro(pago.getFechaCobro()).build();
    }

    public static PagoActividadReservaResponseDTO toActividadReservaResponseDTO(Pago pago) {
        return PagoActividadReservaResponseDTO.builder()
                .fechaCobro(pago.getFechaCobro())
                .monto(pago.getMonto())
                .formaCobro(pago.getFormaCobro())
                .idUsuario(pago.getUsuario() != null ? pago.getUsuario().getId() : null)
                .idActividad(pago.getActividad() != null ? pago.getActividad().getId() : null)
                .idReserva(pago.getReserva() != null ? pago.getReserva().getId() : null)
                .build();
    }

    // Para respuestas generales
    public static PagoResponseDTO toResponseDTO(Pago pago) {
        return PagoResponseDTO.builder()
                .fechaCobro(pago.getFechaCobro())
                .monto(pago.getMonto())
                .formaCobro(pago.getFormaCobro())
                .cuota(pago.getCuota())
                .idUsuario(pago.getUsuario() != null ? pago.getUsuario().getId() : null)
                .idActividad(pago.getActividad() != null ? pago.getActividad().getId() : null)
                .idReserva(pago.getReserva() != null ? pago.getReserva().getId() : null)
                .build();
    }
}
