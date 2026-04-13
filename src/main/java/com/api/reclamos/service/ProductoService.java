package com.api.reclamos.service;

import com.api.reclamos.DTO.ProductoDTO;
import com.api.reclamos.models.Producto;
import com.api.reclamos.repository.ProductoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductoService {

    private final ProductoRepository repository;

    private ProductoDTO mapToResponseDTO(Producto p){
        return new ProductoDTO(
            p.getId(),
            p.getNombre()
        );
    }

    public List<ProductoDTO> listarActivos(){
        return repository.findByActivoTrue()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public List<ProductoDTO> listarTodos(){
        return repository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public Producto obtenerProductoActivo(Long id) {
        Producto p = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Producto no encontrado: " + id)
                );

        if (!p.getActivo()) {
            throw new IllegalArgumentException("Producto inactivo: " + id);
        }

        return p;
    }

}
