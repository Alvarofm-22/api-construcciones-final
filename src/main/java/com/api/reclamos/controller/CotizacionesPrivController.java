package com.api.reclamos.controller;

import com.api.reclamos.DTO.CotizacionResponseDTO;
import com.api.reclamos.DTO.EstadoRequest;
import com.api.reclamos.models.Usuario;
import com.api.reclamos.service.CotizacionService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/priv/cotizaciones")
public class CotizacionesPrivController {

    @Autowired
    private final CotizacionService cotizacionService;

    // =======================
    // Listar cotizaciones
    // =======================
    @GetMapping
    public ResponseEntity<List<CotizacionResponseDTO>> listar() {
        return ResponseEntity.ok(cotizacionService.listarCotizaciones());
    }

    // =======================
    // Actualizar estado
    // =======================
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarEstado(
            @PathVariable Long id,
            @RequestBody EstadoRequest request,
            @AuthenticationPrincipal Usuario usuario) {

        cotizacionService.actualizarEstadoCotizacion(id, request.getId(), usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CotizacionResponseDTO> obtener(@PathVariable Long id){
        return ResponseEntity.ok(cotizacionService.obtenerPorId(id));
    }

    @GetMapping("/numero/{numero}")
    public ResponseEntity<CotizacionResponseDTO> obtenerPorNumero(@PathVariable String numero) {
        return ResponseEntity.ok(cotizacionService.obtenerPorNumero(numero));
    }



}
