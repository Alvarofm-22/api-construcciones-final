package com.api.reclamos.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmpleadoResponseDTO {

    private Long id;
    private String nombres;
    private String apellidos;
    private String tipoDocumento;
    private String documento;
    private String telefono;
    private String email;

    private Long distritoId;
    private String distrito; // 👈 nombre del distrito
}