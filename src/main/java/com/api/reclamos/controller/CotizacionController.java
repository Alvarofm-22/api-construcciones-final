package com.api.reclamos.controller;

import com.api.reclamos.models.Usuario;
import com.api.reclamos.service.CotizacionService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.api.reclamos.DTO.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@AllArgsConstructor
@RestController
@RequestMapping("/api/public/cotizaciones")
public class CotizacionController {

    @Autowired
    private final CotizacionService cotizacionService;

    // =======================
    // Crear cotización
    // =======================
    @PostMapping
    public ResponseEntity<CotizacionResponseDTO> crear(
            @Valid @RequestBody CotizacionCreateDTO dto
    ) {
        CotizacionResponseDTO response = cotizacionService.crearCotizacion(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


}
