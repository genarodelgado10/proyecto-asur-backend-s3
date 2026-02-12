package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadRequestDTO;
import manosunidasuy.proyectoasurs3.dto.funcionalidad.FuncionalidadResponseDTO;
import manosunidasuy.proyectoasurs3.mapper.FuncionalidadMapper;
import manosunidasuy.proyectoasurs3.model.Funcionalidad;
import manosunidasuy.proyectoasurs3.repository.FuncionalidadRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class FuncionalidadService {

    private final FuncionalidadRepository funcionalidadRepository;

    @Autowired
    public FuncionalidadService(FuncionalidadRepository funcionalidadRepository) {
        this.funcionalidadRepository = funcionalidadRepository;
    }


    public FuncionalidadResponseDTO crearFuncionalidad(FuncionalidadRequestDTO dto) {
        if (funcionalidadRepository.existsByNombre(dto.getNombre())) {
            throw new IllegalArgumentException("Ya existe una funcionalidad con ese nombre.");
        }

        Funcionalidad funcionalidad = FuncionalidadMapper.toEntity(dto);
        funcionalidadRepository.save(funcionalidad);

        return FuncionalidadMapper.toDTO(funcionalidad);
    }

    public FuncionalidadResponseDTO obtenerFuncionalidadPorId(int id) {
        Funcionalidad funcionalidad = funcionalidadRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Funcionalidad no encontrada con ID: " + id));

        return FuncionalidadMapper.toDTO(funcionalidad);
    }



    public List<FuncionalidadResponseDTO> listarFuncionalidadesPorEstado(Boolean estado, Pageable pageable) {
        Page<Funcionalidad> funcionalidades;

        if (estado != null) {
            funcionalidades = funcionalidadRepository.findByEstado(estado, pageable);
        } else {
            funcionalidades = funcionalidadRepository.findAll(pageable);
        }

        return funcionalidades.stream()
                .map(FuncionalidadMapper::toDTO)
                .collect(Collectors.toList());
    }

    public FuncionalidadResponseDTO modificarFuncionalidad(int id, FuncionalidadRequestDTO dto) {
        Funcionalidad funcionalidad = funcionalidadRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Funcionalidad no encontrada con ID: " + id));

        if (!funcionalidad.getNombre().equals(dto.getNombre())) {
            throw new IllegalArgumentException("No se permite modificar el nombre de la funcionalidad.");
        }

        funcionalidad.setDescripcion(dto.getDescripcion());
        funcionalidad.setEstado(dto.getEstado());

        funcionalidadRepository.save(funcionalidad);

        return FuncionalidadMapper.toDTO(funcionalidad);
    }


    public void eliminarFuncionalidad(int id) {
        Funcionalidad funcionalidad = funcionalidadRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Funcionalidad no encontrada con ID: " + id));

        funcionalidad.setEstado(false);
        funcionalidadRepository.save(funcionalidad);
    }


    public void reactivarFuncionalidad(int id) {
        Funcionalidad funcionalidad = funcionalidadRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Funcionalidad no encontrada con ID: " + id));

        funcionalidad.setEstado(true);
        funcionalidadRepository.save(funcionalidad);
    }
}

