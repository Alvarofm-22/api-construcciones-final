package com.api.reclamos.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class CotizacionItemResponseDTO {

    private Long productoId;
    private String productoNombre;
    private Integer cantidad;
    private String unidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
}