package com.api.reclamos.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "distritos")
@Getter
@Setter
public class Distrito extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre = "Otros";

    @Column(nullable = false)
    private Boolean isActive = true;

}
