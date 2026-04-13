package com.api.reclamos.models;

import com.api.reclamos.Enum.TipoEstado;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "estados")
@Getter
@Setter
public class Estado extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Enumerated(EnumType.STRING)
    private TipoEstado tipo;

    private String descripcion;
    private Integer orden;
    private Boolean isActive = true;

}
