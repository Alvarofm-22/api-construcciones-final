package com.api.reclamos.DTO;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TarifaRequestDTO {

    @NotNull(message = "El producto es obligatorio")
    @Positive(message = "Producto inválido")
    private Long productoId;

    @NotNull(message = "El distrito es obligatorio")
    @Positive(message = "Distrito inválido")
    private Long distritoId;

    @NotNull(message = "El precio unitario es obligatorio")
    @Positive(message = "Debe ser mayor a 0")
    @Digits(integer = 6, fraction = 2)
    private BigDecimal precioUnitario;

    @NotNull(message = "El estado es obligatorio")
    private Boolean activo;
}