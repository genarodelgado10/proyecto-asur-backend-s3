package manosunidasuy.proyectoasurs3.service;

import manosunidasuy.proyectoasurs3.dto.telefono.TelefonoRequestDTO;
import manosunidasuy.proyectoasurs3.dto.telefono.TelefonoResponseDTO;
import manosunidasuy.proyectoasurs3.mapper.TelefonoMapper;
import manosunidasuy.proyectoasurs3.model.Telefono;
import manosunidasuy.proyectoasurs3.repository.TelefonoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TelefonoService {

    private final TelefonoRepository telefonoRepository;

    public TelefonoService(TelefonoRepository telefonoRepository) {
        this.telefonoRepository = telefonoRepository;
    }

    public List<TelefonoResponseDTO> agregar(List<TelefonoRequestDTO> requestList) {
        List<Telefono> telefonos = requestList.stream()
                .map(TelefonoMapper::toEntity)
                .collect(Collectors.toList());

        List<Telefono> guardados = telefonoRepository.saveAll(telefonos);

        return guardados.stream()
                .map(TelefonoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<TelefonoResponseDTO> listarPorId(Integer id) {
        List<Telefono> telefonos = (id == null)
                ? telefonoRepository.findAll()
                : telefonoRepository.findByIdIdUsuario(id);

        return telefonos.stream()
                .map(TelefonoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }


    public List<TelefonoResponseDTO> listarPorIdPages(Integer id, Pageable pageable){
        Page<Telefono> telefonoPage;

        if(id == null){
            telefonoPage = telefonoRepository.findAll(pageable);
        } else {
            telefonoPage = telefonoRepository.findByIdIdUsuario(id, pageable);
        }
        return telefonoPage.stream().map(TelefonoMapper::toResponseDTO).collect(Collectors.toList());
    }
}
