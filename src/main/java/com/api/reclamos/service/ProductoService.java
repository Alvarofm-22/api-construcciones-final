package com.api.reclamos.service;

import com.api.reclamos.DTO.ProductoDTO;
import com.api.reclamos.DTO.ProductoRequestDTO;
import com.api.reclamos.DTO.ProductoResponseDTO;
import com.api.reclamos.mapper.ProductoMapper;
import com.api.reclamos.models.Producto;
import com.api.reclamos.models.TipoProducto;
import com.api.reclamos.models.UnidadMedida;
import com.api.reclamos.repository.ProductoRepository;
import com.api.reclamos.repository.TipoProductoRepository;
import com.api.reclamos.repository.UnidadMedidaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductoService {

    private final ProductoRepository repository;
    private final TipoProductoRepository tipoProductoRepository;
    private final UnidadMedidaRepository unidadMedidaRepository;

    public List<ProductoDTO> listarActivosComboBox(){
        return repository.findByActivoTrue()
                .stream()
                .sorted((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()))
                .map(ProductoMapper::toComboDTO)
                .toList();
    }

    public Producto obtenerProductoActivo(Long id) {
        Producto p = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Producto no encontrado: " + id)
                );

        if (!p.getActivo()) {
            throw new IllegalArgumentException("Producto inactivo: " + id);
        }

        return p;
    }

    // Crear producto
    public ProductoResponseDTO crear(ProductoRequestDTO dto){

        TipoProducto tipo = tipoProductoRepository.findById(dto.getTipoProductoId())
                .orElseThrow(() -> new IllegalArgumentException("TipoProducto no existe"));

        UnidadMedida unidad = unidadMedidaRepository.findById(dto.getUnidadMedidaId())
                .orElseThrow(() -> new IllegalArgumentException("UnidadMedida no existe"));

        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setTipoProducto(tipo);
        producto.setUnidadMedida(unidad);
        producto.setActivo(dto.getActivo());

        return ProductoMapper.toDTO(repository.save(producto));
    }

    // Listar todos
    public List<ProductoResponseDTO> listarTodos(){
        return repository.findAll()
                .stream()
                .map(ProductoMapper::toDTO)
                .toList();
    }

    // Listar activos
    public List<ProductoResponseDTO> listarActivos(){
        return repository.findByActivoTrue()
                .stream()
                .map(ProductoMapper::toDTO)
                .toList();
    }


    // 🔍 Buscar producto por ID
    public ProductoResponseDTO obtenerPorId(Long id){
        Producto producto = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Producto no encontrado: " + id)
                );

        return ProductoMapper.toDTO(producto);
    }

    public ProductoResponseDTO actualizar(Long id, ProductoRequestDTO dto){

        // 🔍 Buscar producto existente
        Producto producto = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Producto no encontrado: " + id)
                );

        // 🔍 Validar relaciones
        TipoProducto tipo = tipoProductoRepository.findById(dto.getTipoProductoId())
                .orElseThrow(() -> new IllegalArgumentException("TipoProducto no existe"));

        UnidadMedida unidad = unidadMedidaRepository.findById(dto.getUnidadMedidaId())
                .orElseThrow(() -> new IllegalArgumentException("UnidadMedida no existe"));

        // ✏️ Actualizar campos
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setTipoProducto(tipo);
        producto.setUnidadMedida(unidad);
        producto.setActivo(dto.getActivo());

        // 💾 Guardar cambios
        return ProductoMapper.toDTO(repository.save(producto));
    }

    public List<ProductoResponseDTO> buscar(String nombre, Boolean activo){

        List<Producto> lista = repository.buscar(nombre, activo);

        return lista.stream()
                .map(ProductoMapper::toDTO)
                .toList();
    }
}