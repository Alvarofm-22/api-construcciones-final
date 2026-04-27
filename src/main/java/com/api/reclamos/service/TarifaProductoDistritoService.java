package com.api.reclamos.service;

import com.api.reclamos.DTO.TarifaRequestDTO;
import com.api.reclamos.DTO.TarifaResponseDTO;
import com.api.reclamos.DTO.TarifasComboDTO;
import com.api.reclamos.models.Distrito;
import com.api.reclamos.models.Producto;
import com.api.reclamos.models.TarifaProductoDistrito;
import com.api.reclamos.repository.DistritoRepository;
import com.api.reclamos.repository.ProductoRepository;
import com.api.reclamos.repository.TarifaProductoDistritoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TarifaProductoDistritoService {

    private final TarifaProductoDistritoRepository repository;
    private final ProductoRepository productoRepository;
    private final DistritoRepository distritoRepository;

    // LISTAR TARIFAS
    public List<TarifaResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // CREAR TARIFA
    public TarifaResponseDTO crear(TarifaRequestDTO dto) {

        // Validar duplicado
        if (repository.existsByProductoIdAndDistritoId(dto.getProductoId(), dto.getDistritoId())) {
            throw new RuntimeException("Ya existe una tarifa para este producto en este distrito");
        }

        Producto producto = productoRepository.findById(dto.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Distrito distrito = distritoRepository.findById(dto.getDistritoId())
                .orElseThrow(() -> new RuntimeException("Distrito no encontrado"));

        TarifaProductoDistrito tarifa = new TarifaProductoDistrito();
        tarifa.setProducto(producto);
        tarifa.setDistrito(distrito);
        tarifa.setPrecioUnitario(dto.getPrecioUnitario());
        tarifa.setActivo(true);

        return mapToDTO(repository.save(tarifa));
    }

    // COMBOS (productos + distritos)
    public Map<String, List<TarifasComboDTO>> obtenerCombos() {

        List<TarifasComboDTO> productos = productoRepository.findAll()
                .stream()
                .map(p -> new TarifasComboDTO(p.getId(), p.getNombre()))
                .toList();

        List<TarifasComboDTO> distritos = distritoRepository.findAll()
                .stream()
                .map(d -> new TarifasComboDTO(d.getId(), d.getNombre()))
                .toList();

        Map<String, List<TarifasComboDTO>> response = new HashMap<>();
        response.put("productos", productos);
        response.put("distritos", distritos);

        return response;
    }

    // Mapper
    private TarifaResponseDTO mapToDTO(TarifaProductoDistrito t) {
        return new TarifaResponseDTO(
                t.getId(),
                t.getProducto().getId(),
                t.getProducto().getNombre(),
                t.getDistrito().getId(),
                t.getDistrito().getNombre(),
                t.getPrecioUnitario(),
                t.getActivo()
        );
    }
}