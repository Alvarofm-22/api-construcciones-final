package com.api.reclamos.controller;

import com.api.reclamos.DTO.TipoProductoDTO;
import com.api.reclamos.service.TipoProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/priv/tipo-producto")
@RequiredArgsConstructor
public class TipoProductoController {

    private final TipoProductoService service;

    @GetMapping
    public List<TipoProductoDTO> listar() {
        return service.listar();
    }
}