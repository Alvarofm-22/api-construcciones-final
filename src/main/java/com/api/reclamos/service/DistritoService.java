package com.api.reclamos.service;

import com.api.reclamos.DTO.DistritoDTO;
import com.api.reclamos.DTO.DistritoRequestDTO;
import com.api.reclamos.DTO.DistritoResponseDTO;
import com.api.reclamos.mapper.DistritoMapper;
import com.api.reclamos.models.Distrito;
import com.api.reclamos.repository.DistritoRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DistritoService {

    private final DistritoRepository repository;


    public List<DistritoDTO> listarActivos(){
        return repository.findByIsActiveTrue()
                .stream()
                .map(DistritoMapper::toComboDTO)
                .toList();
    }


    public Distrito obtenerDistrito(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Distrito no encontrado: " + id)
                );
    }

    // LISTAR CON FILTROS Y PAGINACIÓN
    public Page<DistritoResponseDTO> buscar(String nombre, Boolean activo, Pageable pageable){
        return repository
                .findByNombreContainingIgnoreCaseAndIsActive(
                        nombre == null ? "" : nombre,
                        activo == null ? true : activo,
                        pageable
                )
                .map(DistritoMapper::toDTO);
    }

    // CREAR
    public DistritoResponseDTO crear(DistritoRequestDTO dto){
        Distrito d = new Distrito();
        d.setNombre(dto.getNombre());
        d.setIsActive(dto.getIsActive() != null ? dto.getIsActive() : true);

        return DistritoMapper.toDTO(repository.save(d));
    }

    public DistritoResponseDTO actualizar(Long id, DistritoRequestDTO dto){
        Distrito d = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Distrito no encontrado"));

        d.setNombre(dto.getNombre());

        if(dto.getIsActive() != null){
            d.setIsActive(dto.getIsActive());
        }
        return DistritoMapper.toDTO(repository.save(d));
    }
}
