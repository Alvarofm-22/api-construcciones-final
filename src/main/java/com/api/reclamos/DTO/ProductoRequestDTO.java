package com.api.reclamos.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductoRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El tipo de producto es obligatorio")
    private Long tipoProductoId;

    @NotNull(message = "La unidad de medida es obligatoria")
    private Long unidadMedidaId;

    private Boolean activo = true;
}