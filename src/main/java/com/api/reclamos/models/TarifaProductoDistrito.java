package com.api.reclamos.models;

import com.api.reclamos.Enum.TipoMoneda;
import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(
        name = "tarifas_producto_distrito",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_producto", "id_distrito"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TarifaProductoDistrito extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El producto es obligatorio")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;

    @NotNull(message = "El distrito es obligatorio")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_distrito", nullable = false)
    private Distrito distrito;

    @NotNull(message = "El precio unitario es obligatorio")
    @Positive(message = "El precio unitario debe ser mayor a 0")
    @Digits(integer = 6, fraction = 2, message = "El precio permite hasta 6 enteros y 2 decimales")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 3)
    private TipoMoneda moneda = TipoMoneda.PEN;

    @Column(nullable = false)
    private Boolean activo = true;
}