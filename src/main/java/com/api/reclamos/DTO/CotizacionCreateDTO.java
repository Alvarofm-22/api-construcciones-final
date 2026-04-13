package com.api.reclamos.DTO;

import com.api.reclamos.Enum.TipoCotizacion;
import com.api.reclamos.Enum.TipoDocumento;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;

@Data
public class CotizacionCreateDTO {

    @NotNull
    private TipoDocumento tipoDocumento;

    @NotBlank
    @Size(min = 8, max = 11)
    @Pattern(regexp = "\\d+", message = "El RUC/DNI solo debe contener números")
    private String rucDni;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 3, max = 255)
    private String nombreProyecto;

    @NotBlank
    @Size(min = 5, max = 255)
    private String direccion;

    @NotNull(message = "El distrito es obligatorio")
    private Long distritoId;

    @NotNull
    private TipoCotizacion tipoCotizacion;

    @Valid
    private List<CotizacionItemCreateDTO> items;
}