package com.api.reclamos.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RolResponseDTO {

    private Long id;
    private String nombre;

}