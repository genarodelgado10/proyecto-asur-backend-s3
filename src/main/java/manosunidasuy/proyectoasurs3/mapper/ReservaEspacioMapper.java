package manosunidasuy.proyectoasurs3.mapper;

import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEspacioRequestDTO;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEspacioResponseDTO;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.ReservaEstadoResponse;
import manosunidasuy.proyectoasurs3.dto.reservaespacio.admin.ReservaEspacioResponseAdmin;
import manosunidasuy.proyectoasurs3.model.ReservaEspacio;
import org.springframework.stereotype.Component;

@Component
public class ReservaEspacioMapper {


public ReservaEspacio requestAReservaEspacio(ReservaEspacioRequestDTO dto){
    ReservaEspacio reservaEspacio = new ReservaEspacio();
    reservaEspacio.setFecha_reserva(dto.getFecha_reserva());
    reservaEspacio.setHora_reserva(dto.getHora_reserva());
    reservaEspacio.setDuracion(dto.getDuracion());
    reservaEspacio.setCantidad_personas(dto.getCantidad_personas());
    reservaEspacio.setImp_pagado(dto.getImp_pagado());
    return reservaEspacio;
}

public ReservaEspacioResponseDTO reservaADTO(ReservaEspacio reservaEspacio){
    ReservaEspacioResponseDTO dto = new ReservaEspacioResponseDTO();
    dto.setId(reservaEspacio.getId());
    dto.setNombreEspacio(reservaEspacio.getEspacio().getNombre());
    dto.setFecha_reserva(reservaEspacio.getFecha_reserva());
    dto.setHora_reserva(reservaEspacio.getHora_reserva());
    dto.setDuracion(reservaEspacio.getDuracion());
    dto.setCantidad_personas(reservaEspacio.getCantidad_personas());
    dto.setVencimiento_sena(reservaEspacio.getVencimiento_sena());
    dto.setFec_pago_senia(reservaEspacio.getFec_pago_senia());
    dto.setImp_pagado(reservaEspacio.getImp_pagado());
    dto.setImp_a_pagar(reservaEspacio.getImp_a_pagar());
    dto.setSaldo_pend(reservaEspacio.getSaldo_pend());
    dto.setConf_reserva(reservaEspacio.getConf_reserva());
    dto.setHora_conf_reserva(reservaEspacio.getHora_conf_reserva());
    dto.setResCancelada(reservaEspacio.getResCancelada());
    return dto;
}

public ReservaEspacioResponseAdmin reservaAAdminDTO(ReservaEspacio reservaEspacio){
    ReservaEspacioResponseAdmin dto = new ReservaEspacioResponseAdmin();
    dto.setId(reservaEspacio.getId());
    dto.setIdEspacio(reservaEspacio.getEspacio().getId());
    dto.setFechaReserva(reservaEspacio.getFecha_reserva());
    dto.setHoraReserva(reservaEspacio.getHora_reserva());
    dto.setDuracion(reservaEspacio.getDuracion());
    dto.setCantidadPersonas(reservaEspacio.getCantidad_personas());
    dto.setVencimientoSena(reservaEspacio.getVencimiento_sena());
    dto.setFechPagoSena(reservaEspacio.getFec_pago_senia());
    dto.setImpPagado(reservaEspacio.getImp_pagado());
    dto.setImpAPagar(reservaEspacio.getImp_a_pagar());
    dto.setSaldoPend(reservaEspacio.getSaldo_pend());
    dto.setConfReserva(reservaEspacio.getConf_reserva());
    dto.setHoraConfReserva(reservaEspacio.getHora_conf_reserva());
    dto.setIdUsuario(reservaEspacio.getUsuario().getId());
    dto.setResCancelada(reservaEspacio.getResCancelada());
    return dto;
}
    public ReservaEstadoResponse reservaAEstadoResp(ReservaEspacio reserva){
        ReservaEstadoResponse reservaEstadoResponse = new ReservaEstadoResponse();
        reservaEstadoResponse.setId(reserva.getId());
        reservaEstadoResponse.setResCancelada(reserva.getResCancelada());
        return reservaEstadoResponse;
    }


}
