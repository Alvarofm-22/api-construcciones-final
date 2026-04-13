package com.api.reclamos.DTO;

import com.api.reclamos.Enum.TipoReclamo;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReclamoDTO {

    private Long id;
    private String nombre;
    private TipoReclamo tipo;
    private String estado;
    private LocalDateTime fechaRegistro;
    private String numeroReclamo;
}