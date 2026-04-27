package com.api.reclamos.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductoResponseDTO {

    private Long id;
    private String nombre;
    private String descripcion;

    private Long tipoProductoId;   // ✅ AGREGAR
    private String tipoProducto;

    private Long unidadMedidaId;   // ✅ AGREGAR
    private String unidadMedida;

    private Boolean activo;
}