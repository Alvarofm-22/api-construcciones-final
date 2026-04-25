package com.api.reclamos.controller;

import com.api.reclamos.DTO.RolRequestDTO;
import com.api.reclamos.DTO.RolResponseDTO;
import com.api.reclamos.service.RolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/priv/roles")
public class RolController {

    private final RolService rolService;

    // 🔹 LISTAR
    @GetMapping
    public ResponseEntity<List<RolResponseDTO>> listar() {
        return ResponseEntity.ok(rolService.listar());
    }

    // 🔹 BUSCAR
    @GetMapping("/buscar")
    public ResponseEntity<List<RolResponseDTO>> buscar(
            @RequestParam String texto
    ) {
        return ResponseEntity.ok(rolService.buscar(texto));
    }

    // 🔹 REGISTRAR
    @PostMapping
    public ResponseEntity<RolResponseDTO> registrar(
            @Valid @RequestBody RolRequestDTO dto
    ) {
        return ResponseEntity.ok(rolService.registrarRol(dto));
    }

    // 🔹 ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<RolResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody RolRequestDTO dto
    ) {
        return ResponseEntity.ok(rolService.actualizar(id, dto));
    }
}