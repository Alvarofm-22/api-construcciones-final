package com.api.reclamos.controller;

import com.api.reclamos.DTO.UsuarioRegistroDTO;
import com.api.reclamos.DTO.UsuarioResponseDTO;
import com.api.reclamos.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> registrar(@Valid @RequestBody UsuarioRegistroDTO dto){
        UsuarioResponseDTO response = usuarioService.registrarUsuario(dto);
        return ResponseEntity.ok(response);
    }
}