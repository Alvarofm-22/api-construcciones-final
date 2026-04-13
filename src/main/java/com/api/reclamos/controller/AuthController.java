package com.api.reclamos.controller;

import com.api.reclamos.DTO.LoginDTO;
import com.api.reclamos.DTO.UsuarioResponseDTO;
import com.api.reclamos.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<UsuarioResponseDTO> login(@Valid @RequestBody LoginDTO dto){
        UsuarioResponseDTO response = usuarioService.login(dto);
        return ResponseEntity.ok(response);
    }


}