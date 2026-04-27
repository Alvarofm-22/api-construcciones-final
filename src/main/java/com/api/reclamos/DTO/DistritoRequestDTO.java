package com.api.reclamos.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DistritoRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private Boolean isActive = true;
}