package com.api.reclamos.repository;

import com.api.reclamos.models.TarifaProductoDistrito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TarifaProductoDistritoRepository extends JpaRepository<TarifaProductoDistrito, Long> {

    Optional<TarifaProductoDistrito> findByProductoIdAndDistritoIdAndActivoTrue(
            Long productoId,
            Long distritoId
    );

    boolean existsByProductoIdAndDistritoId(Long productoId, Long distritoId);

}
