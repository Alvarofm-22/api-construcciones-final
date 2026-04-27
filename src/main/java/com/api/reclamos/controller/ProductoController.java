package com.api.reclamos.controller;

import com.api.reclamos.DTO.ProductoDTO;
import com.api.reclamos.service.ProductoService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/public/productos")
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> listar(){
        List<ProductoDTO> lista = productoService.listarActivosComboBox();
        return ResponseEntity.ok(lista);
    }

}
