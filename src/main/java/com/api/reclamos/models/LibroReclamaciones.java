package com.api.reclamos.models;

import com.api.reclamos.Enum.TipoBienContratado;
import com.api.reclamos.Enum.TipoDocumento;
import com.api.reclamos.Enum.TipoReclamo;
import com.api.reclamos.Enum.TipoMoneda;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "libro_reclamaciones")
public class LibroReclamaciones extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Datos del consumidor
    @Column(nullable = false)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoDocumento tipoDocumento;

    @Column(nullable = false, length = 11)
    private String documento;

    @Column(nullable = false)
    private String domicilio;

    @Column(nullable = false)
    private String telefono;

    @Column(nullable = false)
    private String email;

    private String representante;

    // PRODUCTO / SERVICIO
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoBienContratado bienContratado;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoMoneda tipoMoneda; // SOLES o DOLARES

    @Column(precision = 10, scale = 2)
    private BigDecimal montoReclamado;

    @Column(nullable = false, length = 2000)
    private String descripcionBien;

    // Reclamo / Queja
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoReclamo tipo; // RECLAMO o QUEJA

    @Column(nullable = false, length = 2000)
    private String detalle;

    @Column(nullable = false, length = 2000)
    private String pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(nullable = false)
    private LocalDateTime fechaRegistro;

    @Column(unique = true)
    private String numeroReclamo;

}
