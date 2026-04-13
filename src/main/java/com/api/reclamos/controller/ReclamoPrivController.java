package com.api.reclamos.controller;

import com.api.reclamos.DTO.EstadoRequest;
import com.api.reclamos.DTO.ReclamoResponseDTO;
import com.api.reclamos.models.Usuario;
import com.api.reclamos.service.ReclamoService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/priv/libro-reclamaciones")
public class ReclamoPrivController {

    private final ReclamoService reclamoService;

    @GetMapping
    public ResponseEntity<List<ReclamoResponseDTO>> listar() {
        return ResponseEntity.ok(reclamoService.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReclamoResponseDTO> actualizarEstado(
            @PathVariable Long id,
            @RequestBody EstadoRequest request,
            @AuthenticationPrincipal Usuario usuario
    ) {
        reclamoService.actualizarEstadoReclamo(id, request.getId(), usuario);
        return ResponseEntity.ok(reclamoService.obtenerPorId(id));
    }
}