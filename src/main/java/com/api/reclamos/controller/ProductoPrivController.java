package com.api.reclamos.controller;

import com.api.reclamos.DTO.ProductoRequestDTO;
import com.api.reclamos.DTO.ProductoResponseDTO;
import com.api.reclamos.service.ProductoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/priv/productos")
public class ProductoPrivController {

    private final ProductoService productoService;

    //Crear
    @PostMapping
    public ProductoResponseDTO crear(@Valid @RequestBody ProductoRequestDTO dto){
        return productoService.crear(dto);
    }

    // Listar todos
    @GetMapping
    public List<ProductoResponseDTO> listarTodos(){
        return productoService.listarTodos();
    }

    //Listar activos
    @GetMapping("/activos")
    public List<ProductoResponseDTO> listarActivos(){
        return productoService.listarActivos();
    }

    // 🔍 Obtener por ID
    @GetMapping("/{id}")
    public ProductoResponseDTO obtenerPorId(@PathVariable Long id){
        return productoService.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public ProductoResponseDTO actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoRequestDTO dto
    ){
        return productoService.actualizar(id, dto);
    }

    @GetMapping("/buscar")
    public List<ProductoResponseDTO> buscar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) Boolean activo
    ){
        return productoService.buscar(nombre, activo);
    }
}