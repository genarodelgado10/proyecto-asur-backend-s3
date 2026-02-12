package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.actividad.*;
import manosunidasuy.proyectoasurs3.dto.actividad.admin.ActividadResponseAdmin;
import manosunidasuy.proyectoasurs3.enums.TipoUsuario;
import manosunidasuy.proyectoasurs3.filters.ActividadRepositoryCustom;
import manosunidasuy.proyectoasurs3.mapper.ActividadMapper;
import manosunidasuy.proyectoasurs3.model.*;
import manosunidasuy.proyectoasurs3.repository.*;
import manosunidasuy.proyectoasurs3.utils.UsuarioHeader;
import manosunidasuy.proyectoasurs3.validaciones.ActividadValidar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ActividadService {
    @Autowired
    private ActividadRepository actividadRepository;
    @Autowired
    private ActividadMapper actividadMapper;
    @Autowired
    private TipoActividadRepository tipoActividadRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private EspacioRepository espacioRepository;
    @Autowired
    private ActividadRepositoryCustom actividadRepositoryCustom;
    @Autowired
    private UsuarioHeader usuarioHeader;
    @Autowired
    private InsActividadRepository inscripcionRepository;

    public ActividadResponseDTO crearActividad(ActividadRequestDTO dto) {
        Usuario usuario = usuarioHeader.obtenerUsuarioHeader();

        ActividadValidar.validaciones(dto.getNombre(), dto.getFec_actividad(),dto.getFecha_apertura(),dto.getInscripcion(),
                dto.getDuracion(),dto.getHoraActividad(),dto.getEspacio(),dto.getCosto(),dto.getTipo_pago(),actividadRepository);

        Actividad actividad = actividadMapper.requestAActividad(dto);
        actividad.setUsuario(usuario);
        if (actividad.getEstado() == null){
            actividad.setEstado(false);
        }

        actividad=actividadRepository.save(actividad);
        return actividadMapper.actividadADTO(actividad);
    }

    public List<?> listarActividades(String nombreActividad, Integer idTipoActividad,
                                                        LocalDate fecha, Integer costo, Boolean estado,Boolean inscripcion, int pageNumber, int pageSize){

        actualizarEstadoActividadesVencidas();
        Usuario user = usuarioHeader.obtenerUsuarioHeader();
        List<Actividad> actividades = actividadRepositoryCustom.filterActividades(nombreActividad, idTipoActividad,fecha,costo,estado,inscripcion,pageNumber,pageSize);
        if(user.getTipoUsuario() == TipoUsuario.ADMIN){
            return actividades.stream().map(actividad -> actividadMapper.actividadAAdminDTO(actividad)).collect(Collectors.toList());
        } else {
            return actividadMapper.filtroADTO(actividadRepositoryCustom.filterActividades(nombreActividad, idTipoActividad,fecha,costo,estado,inscripcion,pageNumber,pageSize));
        }
    }

    public ActividadResponseUpdate modificarActividad(long id, ActividadRequestUpdate dto) {
        LocalDate fechaActual = LocalDate.now();
        LocalDate fechaLimite = dto.getFec_actividad();
        LocalDate fechaLimiteIns = dto.getFecha_apertura();
        TipoActividad tipo = tipoActividadRepository.findById(dto.getTipoActividad())
                .orElseThrow(() -> new NoSuchElementException("Tipo de actividad no encontrado"));
        Espacio espacio = espacioRepository.findById(dto.getEspacio())
                .orElseThrow(() -> new NoSuchElementException("Espacio no encontrado"));

        if(!fechaActual.isAfter(fechaLimite) || fechaLimiteIns!= null && !fechaLimiteIns.isAfter(fechaActual)){

            return actividadRepository.findById(id)
                    .map(actividad -> {
                        actividad.setDescripcion(dto.getDescripcion());
                        actividad.setObjetivo(dto.getObjetivo());
                        actividad.setFechaActividad(dto.getFec_actividad());
                        actividad.setHoraActividad(dto.getHoraActividad());
                        actividad.setDuracion(dto.getDuracion());
                        actividad.setInscripcion(dto.getInscripcion());
                        actividad.setFormaPago(dto.getTipo_pago());
                        actividad.setCosto(dto.getCosto());
                        actividad.setFechaInscripcion(dto.getFecha_apertura());
                        actividad.setObservaciones(dto.getObservaciones());
                        actividad.setEspacio(espacio);
                        actividad.setTipoActividad(tipo);

                        actividadRepository.save(actividad);
                        return actividadMapper.updateADTO(actividad);
                    })
                    .orElseThrow(()-> new NoSuchElementException("Actividad no encontrada con id: " + id));

        }else {
            throw new IllegalStateException("No se puede modificar la actividad: ya comenzó, finalizó o la inscripción ya está abierta.");
        }
    }
    public ActividadResponseDTO obtenerPorId(Long id){
        Optional<Actividad> actividad = actividadRepository.findById(id);
        return actividadMapper.actividadADTO(actividad.get());
    }
    public IdActividadDTO obtenerIdActividadPorNombre(String nombre){
        Actividad actividad = actividadRepository.findByNombreContainingIgnoreCase(nombre).getFirst();
        return actividadMapper.idActividadDTO(actividad);
    }

    public List<ActividadResponseDTO> misActividades(){
        Usuario usuario = usuarioHeader.obtenerUsuarioHeader();
        List<InscripcionActividad> inscripciones = inscripcionRepository.findById_IdUsuario(usuario.getId());
        inscripciones.removeIf(InscripcionActividad::getInsCancelada);
        List<Actividad> actividades = inscripciones.stream().map(inscripcionActividad -> actividadRepository.findById(inscripcionActividad.getActividad().getId()).get()).toList();
        return actividades.stream().map(actividad -> actividadMapper.actividadADTO(actividad)).toList();
    }

    public void eliminarActividad(long id) {
        Optional<Actividad> actividad = actividadRepository.findById(id);
        if(actividad.isEmpty()){
            throw new NoSuchElementException("Actividad no encontrada con id: " + id);
        }

        Actividad actividadAux = actividad.get();
        if (!actividadAux.getEstado()) {
            throw new IllegalStateException("La actividad con el id: " + id + " ya se encuentra inactivo.");
        }
        actividadAux.setEstado(false);
        actividadRepository.save(actividadAux);
    }
    public ActividadEstadoResponse modificarEstado(long id){
        Optional<Actividad> actividad = actividadRepository.findById(id);
        if(actividad.isEmpty()){
            throw new NoSuchElementException(); // Cambiar excepcion
        }
        if(actividad.get().getEstado()){
            throw new IllegalStateException(); // Cambiar Excepcion
        }
        actividad.get().setEstado(true);
        return actividadMapper.actAEstadoResp(actividadRepository.save(actividad.get()));
    }
    private void actualizarEstadoActividadesVencidas() {
        LocalDate hoy = LocalDate.now();
        List<Actividad> actividadesVigentes = actividadRepository.findByFechaActividadBefore(hoy);

        for (Actividad actividad : actividadesVigentes) {
            if (Boolean.TRUE.equals(actividad.getEstado())) {
                actividad.setEstado(false);
                actividadRepository.save(actividad);
            }
        }
    }


}
