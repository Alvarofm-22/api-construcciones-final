package com.api.reclamos.service;

import com.api.reclamos.DTO.TipoProductoDTO;
import com.api.reclamos.repository.TipoProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TipoProductoService {

    private final TipoProductoRepository repository;

    public List<TipoProductoDTO> listar() {
        return repository.findAll()
                .stream()
                .map(tp -> new TipoProductoDTO(tp.getId(), tp.getNombre()))
                .toList();
    }
}