package com.api.reclamos.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

import com.api.reclamos.Enum.TipoDocumento;

@Data
public class EmpleadoDTO {

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(min = 2, max = 100)
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(min = 2, max = 100)
    private String apellidos;

    @NotNull(message = "El tipo de documento es obligatorio")
    private TipoDocumento tipoDocumento; // 👈 AÑADIDO

    @NotBlank(message = "El documento es obligatorio")
    @Pattern(regexp = "\\d{8}|\\d{11}", message = "Debe tener 8 (DNI) o 11 (RUC) dígitos")
    private String documento;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "\\d{9}", message = "El teléfono debe tener 9 dígitos")
    private String telefono;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Debe ingresar un correo válido")
    private String email;

    private Long distritoId;
}