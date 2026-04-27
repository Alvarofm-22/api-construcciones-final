package com.api.reclamos.repository;

import com.api.reclamos.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByActivoTrue();

    // 🔍 BUSQUEDA DINÁMICA
    @Query("""
        SELECT p FROM Producto p
        WHERE (:nombre IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
        AND (:activo IS NULL OR p.activo = :activo)
    """)
    List<Producto> buscar(
            @Param("nombre") String nombre,
            @Param("activo") Boolean activo
    );

}

