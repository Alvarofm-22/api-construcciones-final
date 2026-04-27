package com.api.reclamos.repository;

import com.api.reclamos.models.Distrito;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DistritoRepository extends JpaRepository<Distrito, Long> {

    List<Distrito> findByIsActiveTrue();

    Page<Distrito> findByNombreContainingIgnoreCaseAndIsActive(
            String nombre,
            Boolean isActive,
            Pageable pageable
    );
}
