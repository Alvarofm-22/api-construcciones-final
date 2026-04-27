package com.api.reclamos.controller;

import com.api.reclamos.DTO.TarifaRequestDTO;
import com.api.reclamos.DTO.TarifaResponseDTO;
import com.api.reclamos.DTO.TarifasComboDTO;
import com.api.reclamos.service.TarifaProductoDistritoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/priv/tarifas")
@RequiredArgsConstructor
public class TarifaProductoDistritoController {

    private final TarifaProductoDistritoService service;

    // LISTAR
    @GetMapping
    public List<TarifaResponseDTO> listar() {
        return service.listar();
    }

    // CREAR
    @PostMapping
    public TarifaResponseDTO crear(@RequestBody TarifaRequestDTO dto) {
        return service.crear(dto);
    }

    // COMBOS (para selects)
    @GetMapping("/combos")
    public Map<String, List<TarifasComboDTO>> combos() {
        return service.obtenerCombos();
    }
}