package com.api.reclamos.repository;

import com.api.reclamos.models.LibroReclamaciones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface LibroReclamacionesRepository extends JpaRepository<LibroReclamaciones, Long> {

    long countByFechaRegistroBetween(LocalDateTime start, LocalDateTime end);

}
