package com.api.reclamos.controller;

import com.api.reclamos.DTO.*;
import com.api.reclamos.service.DistritoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/api/priv/distritos")
public class DistritoPrivController {

    private final DistritoService service;

    // LISTAR CON FILTROS
    @GetMapping
    public ResponseEntity<Page<DistritoResponseDTO>> listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) Boolean activo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        return ResponseEntity.ok(
                service.buscar(nombre, activo, pageable)
        );
    }

    // CREAR
    @PostMapping
    public ResponseEntity<DistritoResponseDTO> crear(
            @Valid @RequestBody DistritoRequestDTO dto
    ){
        return ResponseEntity.ok(service.crear(dto));
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<DistritoResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody DistritoRequestDTO dto
    ){
        return ResponseEntity.ok(service.actualizar(id, dto));
    }

}