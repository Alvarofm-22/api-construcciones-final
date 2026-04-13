package com.api.reclamos.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UsuarioResponseDTO {

    private Long id;
    private String username;
    private String rol;
    private String nombresEmpleado;
    private Boolean isActive;

    private String token;

}