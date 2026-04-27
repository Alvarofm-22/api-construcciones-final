package com.api.reclamos.controller;

import com.api.reclamos.DTO.UnidadMedidaDTO;
import com.api.reclamos.service.UnidadMedidaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/priv/unidad-medida")
@RequiredArgsConstructor
public class UnidadMedidaController {

    private final UnidadMedidaService service;

    @GetMapping
    public List<UnidadMedidaDTO> listar() {
        return service.listar();
    }
}