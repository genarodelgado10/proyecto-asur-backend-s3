package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.dashboard.ActividadDashboardDTO;
import manosunidasuy.proyectoasurs3.dto.dashboard.EspaciosDashboardDTO;
import manosunidasuy.proyectoasurs3.dto.dashboard.UserDashboardDTO;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.model.ReservaEspacio;
import manosunidasuy.proyectoasurs3.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DashboardService {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private ActividadRepository actividadRepository;
    @Autowired
    private InsActividadRepository insActividadRepository;
    @Autowired
    private EspacioRepository espacioRepository;
    @Autowired
    private ReservaEspacioRepository reservaEspacioRepository;

    public UserDashboardDTO obtenerDatosUser(){
        UserDashboardDTO datos = new UserDashboardDTO();
        datos.setTotal(usuarioRepository.count());
        datos.setSocios(usuarioRepository.countByTipoUsuario(TipoUsuario.SOCIO));
        datos.setAuxiliares(usuarioRepository.countByTipoUsuario(TipoUsuario.AUXILIAR_ADMINISTRATIVO));
        datos.setNoSocios(usuarioRepository.countByTipoUsuario(TipoUsuario.NO_SOCIO));
        datos.setActivados(usuarioRepository.countByEstado(true));
        datos.setDesactivados(usuarioRepository.countByEstado(false));
        return datos;
    }
    public ActividadDashboardDTO obtenerDatosActividad(){
        ActividadDashboardDTO datos = new ActividadDashboardDTO();
        datos.setTotal(actividadRepository.count());
        datos.setActivas(actividadRepository.countActividadByEstado(true));
        datos.setInactivas(actividadRepository.countActividadByEstado(false));
        datos.setFinalizadas(actividadRepository.countActividadByFechaActividadAfter(LocalDate.now()));
        datos.setProximas(actividadRepository.countActividadByFechaActividadBefore(LocalDate.now()));
        datos.setTotalInscripciones(insActividadRepository.count());
        datos.setInscripcionesActivas(insActividadRepository.countByInsCancelada(false));
        datos.setInscripcionesCanceladas(insActividadRepository.countByInsCancelada(true));

        return datos;
    }
    public EspaciosDashboardDTO obtenerDatosEspacios(){
        EspaciosDashboardDTO datos = new EspaciosDashboardDTO();
        datos.setTotal(espacioRepository.count());
        datos.setActivos(espacioRepository.countByEstado(true));
        datos.setInactivos(espacioRepository.countByEstado(false));
        datos.setReservasTotales(reservaEspacioRepository.count());
        datos.setReservasActivas(reservaEspacioRepository.countByResCancelada(false));
        datos.setReservasInactivas(reservaEspacioRepository.countByResCancelada(true));

        return datos;
    }
}
