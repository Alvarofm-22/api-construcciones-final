package com.api.reclamos.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto")
    private Producto producto;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_distrito")
    private Distrito distrito;

    @Column(nullable = false, precision = 10, scale = 4)
    private BigDecimal precioUnitario;

    @Column(nullable = false)
    private Boolean activo = true;
}
