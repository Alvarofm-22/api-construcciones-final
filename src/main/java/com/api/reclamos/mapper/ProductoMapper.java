package com.api.reclamos.mapper;

import com.api.reclamos.DTO.ProductoDTO;
import com.api.reclamos.DTO.ProductoResponseDTO;
import com.api.reclamos.models.Producto;

public class ProductoMapper {

    public static ProductoDTO toComboDTO(Producto p){
        return new ProductoDTO(
                p.getId(),
                p.getNombre()
        );
    }

    public static ProductoResponseDTO toDTO(Producto p){
        return new ProductoResponseDTO(
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),

                p.getTipoProducto().getId(),      // ✅
                p.getTipoProducto().getNombre(),

                p.getUnidadMedida().getId(),      // ✅
                p.getUnidadMedida().getNombre(),

                p.getActivo()
        );
    }
}