package com.api.reclamos.DTO;

import com.api.reclamos.Enum.TipoCotizacion;
import com.api.reclamos.Enum.TipoDocumento;
import com.api.reclamos.models.Estado; // <-- según tu enum real
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class CotizacionResponseDTO {

    private Long id;

    private String numeroCotizacion;
    private String tipoCotizacion;
    private TipoDocumento tipoDocumento;
    private String rucDni;
    private String email;
    private String nombreProyecto;
    private String direccion;

    private Long distritoId;
    private String distritoNombre;

    private String estado;

    private BigDecimal subtotal;
    private BigDecimal igv;
    private BigDecimal total;

    private List<CotizacionItemResponseDTO> items;
}