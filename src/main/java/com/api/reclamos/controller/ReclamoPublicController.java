package com.api.reclamos.controller;

import com.api.reclamos.DTO.ReclamoDTO;
import com.api.reclamos.DTO.ReclamoRequestDTO;
import com.api.reclamos.DTO.ReclamoResponseDTO;
import com.api.reclamos.security.CaptchaService;
import com.api.reclamos.service.ReclamoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/public/libro-reclamaciones")
public class ReclamoPublicController {

    private final CaptchaService captchaService;
    private final ReclamoService reclamoService;

    public ReclamoPublicController(CaptchaService captchaService,
                                   ReclamoService reclamoService) {
        this.captchaService = captchaService;
        this.reclamoService = reclamoService;
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody ReclamoRequestDTO reclamoRequestDTO) {

        if (!captchaService.validar(reclamoRequestDTO.getCaptchaToken())) {
            return ResponseEntity.status(403)
                    .body(Map.of("error", "Captcha inválido"));
        }

        ReclamoResponseDTO response = reclamoService.registrar(reclamoRequestDTO);

        return ResponseEntity.ok(Map.of(
                "numeroReclamo", response.getNumeroReclamo(),
                "estado", response.getEstado()
        ));
    }
}
