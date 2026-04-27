package com.api.reclamos.DTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TarifaRequestDTO {
    private Long productoId;
    private Long distritoId;
    private BigDecimal precioUnitario;
}