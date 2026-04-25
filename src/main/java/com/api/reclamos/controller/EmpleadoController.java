package com.api.reclamos.controller;

import com.api.reclamos.DTO.EmpleadoDTO;
import com.api.reclamos.DTO.EmpleadoResponseDTO;
import com.api.reclamos.models.Empleado;
import com.api.reclamos.service.EmpleadoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/priv/empleados")
@CrossOrigin("*")
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    //LISTAR
    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDTO>> listar() {
        return ResponseEntity.ok(empleadoService.listar());
    }

    // BUSCAR
    @GetMapping("/buscar")
    public ResponseEntity<List<EmpleadoResponseDTO>> buscar(@RequestParam String texto) {
        return ResponseEntity.ok(empleadoService.buscarPorNombreOApellido(texto));
    }

    // 📌 CREAR
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody EmpleadoDTO dto) {
        try {
            Empleado nuevo = empleadoService.crear(dto);
            return ResponseEntity.ok(nuevo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody EmpleadoDTO dto
    ) {
        try {
            Empleado actualizado = empleadoService.actualizar(id, dto);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 🔍 BUSCAR POR DNI / RUC
    @GetMapping("/buscar-documento")
    public ResponseEntity<EmpleadoResponseDTO> buscarPorDocumento(
            @RequestParam String tipo,
            @RequestParam String numero
    ) {
        try {
            return ResponseEntity.ok(
                    empleadoService.buscarPorDocumento(
                            com.api.reclamos.Enum.TipoDocumento.valueOf(tipo.toUpperCase()),
                            numero
                    )
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}