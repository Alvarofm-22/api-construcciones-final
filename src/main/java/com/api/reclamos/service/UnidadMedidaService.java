package com.api.reclamos.service;

import com.api.reclamos.DTO.UnidadMedidaDTO;
import com.api.reclamos.models.UnidadMedida;
import com.api.reclamos.repository.UnidadMedidaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UnidadMedidaService {

    private final UnidadMedidaRepository unidadMedidaRepository;

    private UnidadMedidaDTO mapToResponseDTO(UnidadMedida u){
        return new UnidadMedidaDTO(
                u.getId(),
                u.getNombre()
        );
    }

    public List<UnidadMedidaDTO> listar(){
        return unidadMedidaRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public UnidadMedida obtenerPorNombre(String nombre){
        return unidadMedidaRepository
                .findByNombreIgnoreCase(nombre)
                .orElseThrow(() -> new RuntimeException("Unidad de medida no encontrada: " + nombre));
    }

}
