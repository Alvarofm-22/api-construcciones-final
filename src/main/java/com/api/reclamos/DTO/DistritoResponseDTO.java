package com.api.reclamos.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DistritoResponseDTO {

    private Long id;
    private String nombre;
    private Boolean isActive;

}