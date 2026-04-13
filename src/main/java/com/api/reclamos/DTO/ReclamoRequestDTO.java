package com.api.reclamos.DTO;

import com.api.reclamos.Enum.TipoBienContratado;
import com.api.reclamos.Enum.TipoDocumento;
import com.api.reclamos.Enum.TipoMoneda;
import com.api.reclamos.Enum.TipoReclamo;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ReclamoRequestDTO {

    // =========================
    // Datos del consumidor
    // =========================

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 150, message = "El nombre debe tener entre 2 y 150 caracteres")
    @Pattern(regexp = "^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$", message = "El nombre solo debe contener letras")
    private String nombre;

    @NotNull(message = "Debe seleccionar el tipo de documento")
    private TipoDocumento tipoDocumento;

    @NotBlank(message = "El número de documento es obligatorio")
    private String documento;

    @NotBlank(message = "El domicilio es obligatorio")
    @Size(min = 5, max = 200, message = "El domicilio debe tener entre 5 y 200 caracteres")
    private String domicilio;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^9\\d{8}$", message = "El teléfono debe tener 9 dígitos y comenzar con 9")
    private String telefono;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Debe ingresar un correo válido")
    private String email;

    @Size(max = 150, message = "El representante no debe superar los 150 caracteres")
    private String representante;

    // =========================
    // Bien o servicio
    // =========================

    @NotNull(message = "Debe indicar el bien o servicio contratado")
    private TipoBienContratado bienContratado;

    @NotNull(message = "Debe seleccionar el tipo de moneda")
    private TipoMoneda tipoMoneda;

    @DecimalMin(value = "0.0", inclusive = false, message = "El monto debe ser mayor a 0")
    @Digits(integer = 10, fraction = 2, message = "Formato de monto inválido")
    private BigDecimal montoReclamado;

    @NotBlank(message = "La descripción del bien es obligatoria")
    @Size(max = 2000, message = "Máximo 2000 caracteres")
    private String descripcionBien;

    // =========================
    // Reclamo / Queja
    // =========================

    @NotNull(message = "Debe seleccionar el tipo de reclamo")
    private TipoReclamo tipo;

    @NotBlank(message = "El detalle del reclamo es obligatorio")
    @Size(max = 2000)
    private String detalle;

    @NotBlank(message = "El pedido es obligatorio")
    @Size(max = 2000)
    private String pedido;

    // =========================
    // Relaciones
    // =========================

    private Long estadoId; // opcional (recomendado no enviar desde frontend)

    @NotBlank(message = "Debe validar el captcha")
    private String captchaToken;

}