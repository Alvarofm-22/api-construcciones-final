package com.api.reclamos.controller;

import com.api.reclamos.DTO.UsuarioRegistroDTO;
import com.api.reclamos.DTO.UsuarioResponseDTO;
import com.api.reclamos.service.UsuarioService;
import com.api.reclamos.models.Usuario;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/priv/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    // 🔹 LISTAR
    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listar(
            @AuthenticationPrincipal Usuario usuario
    ){
        validarAdmin(usuario);
        return ResponseEntity.ok(usuarioService.listar());
    }

    // 🔹 BUSCAR
    @GetMapping("/buscar")
    public ResponseEntity<List<UsuarioResponseDTO>> buscar(
            @RequestParam String texto,
            @AuthenticationPrincipal Usuario usuario
    ){
        validarAdmin(usuario);
        return ResponseEntity.ok(usuarioService.buscar(texto));
    }

    // 🔹 REGISTRAR
    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> registrar(
            @Valid @RequestBody UsuarioRegistroDTO dto,
            @AuthenticationPrincipal Usuario usuario
    ){
        validarAdmin(usuario);
        return ResponseEntity.ok(usuarioService.registrarUsuario(dto));
    }

    // 🔹 ACTUALIZAR ESTADO (ACTIVO / INACTIVO)
    @PutMapping("/{id}/estado")
    public ResponseEntity<UsuarioResponseDTO> actualizarEstado(
            @PathVariable Long id,
            @RequestParam Boolean activo,
            @AuthenticationPrincipal Usuario usuario
    ){
        validarAdmin(usuario);
        return ResponseEntity.ok(usuarioService.actualizarEstado(id, activo));
    }

    // 🔒 VALIDAR ADMIN
    private void validarAdmin(Usuario usuario){
        if(usuario == null || !usuario.getRol().getNombre().equalsIgnoreCase("ADMIN")){
            throw new RuntimeException("NO TIENES PERMISOS");
        }
    }
}