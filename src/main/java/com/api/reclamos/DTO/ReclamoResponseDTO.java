package com.api.reclamos.DTO;

import com.api.reclamos.Enum.TipoDocumento;
import com.api.reclamos.Enum.TipoMoneda;
import com.api.reclamos.Enum.TipoReclamo;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ReclamoResponseDTO {

    private Long id;

    private String nombre;
    private TipoDocumento tipoDocumento;
    private String documento;
    private String domicilio;
    private String telefono;
    private String email;
    private String representante;

    private String bienContratado;
    private TipoMoneda tipoMoneda;
    private BigDecimal montoReclamado;
    private String descripcionBien;

    private TipoReclamo tipo;
    private String detalle;
    private String pedido;

    private String estado;
    private LocalDateTime fechaRegistro;
    private String numeroReclamo;
}