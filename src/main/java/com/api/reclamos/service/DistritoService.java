package com.api.reclamos.service;

import com.api.reclamos.DTO.DistritoDTO;
import com.api.reclamos.models.Distrito;
import com.api.reclamos.repository.DistritoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DistritoService {

    private final DistritoRepository repository;

    private DistritoDTO mapToResponseDTO(Distrito d){
        return new DistritoDTO(
                d.getId(),
                d.getNombre()
        );
    }

    public List<DistritoDTO> listarActivos(){
        return repository.findByIsActiveTrue()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public List<DistritoDTO> listarTodos(){
        return repository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public Distrito obtenerDistrito(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Distrito no encontrado: " + id)
                );
    }

}
