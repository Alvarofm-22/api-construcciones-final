package com.api.reclamos.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class TarifaResponseDTO {

    private Long id;

    private Long productoId;
    private String productoNombre;

    private Long distritoId;
    private String distritoNombre;

    private String moneda;
    private BigDecimal precioUnitario;
    private Boolean activo;
}