package com.api.reclamos.controller;

import com.api.reclamos.DTO.DistritoDTO;
import com.api.reclamos.service.DistritoService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/public/distritos")
public class DistritoController {

    private final DistritoService distritoService;

    @GetMapping
    public ResponseEntity<List<DistritoDTO>> listar(){
        List<DistritoDTO> lista = distritoService.listarActivos();
        return ResponseEntity.ok(lista);
    }


}
