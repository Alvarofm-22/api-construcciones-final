package com.api.reclamos.service;

import com.api.reclamos.Enum.TipoEstado;
import com.api.reclamos.models.Estado;
import com.api.reclamos.repository.EstadoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class EstadoService {

    private final EstadoRepository estadoRepository;

    public Estado obtenerEstadoInicial(TipoEstado tipo) {
        return estadoRepository.findFirstByTipoOrderByOrdenAsc(tipo)
                .orElseThrow(() -> new RuntimeException("No hay estado inicial configurado"));
    }

    public Estado obtenerPorId(Long id){
        return estadoRepository.findById(id).orElse(null);
    }
}
