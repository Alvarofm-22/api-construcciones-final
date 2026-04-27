package com.api.reclamos.controller;

import com.api.reclamos.DTO.TarifaRequestDTO;
import com.api.reclamos.DTO.TarifaResponseDTO;
import com.api.reclamos.DTO.TarifasComboDTO;
import com.api.reclamos.service.TarifaProductoDistritoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/priv/tarifas")
@RequiredArgsConstructor
public class TarifaProductoDistritoController {

    private final TarifaProductoDistritoService service;

    @GetMapping
    public List<TarifaResponseDTO> listar() {
        return service.listar();
    }

    @PostMapping
    public TarifaResponseDTO crear(@Valid @RequestBody TarifaRequestDTO dto) {
        return service.crear(dto);
    }

    @PutMapping("/{id}")
    public TarifaResponseDTO actualizar(
            @PathVariable Long id,
            @Valid @RequestBody TarifaRequestDTO dto
    ) {
        return service.actualizar(id, dto);
    }

    @GetMapping("/combos")
    public Map<String, List<TarifasComboDTO>> combos() {
        return service.obtenerCombos();
    }
}