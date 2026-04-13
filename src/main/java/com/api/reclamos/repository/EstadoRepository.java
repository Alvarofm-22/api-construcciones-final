package com.api.reclamos.repository;

import com.api.reclamos.Enum.TipoEstado;
import com.api.reclamos.models.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstadoRepository extends JpaRepository<Estado, Long> {

    Optional<Estado> findFirstByTipoOrderByOrdenAsc(TipoEstado tipo);
    Optional<Estado> findByNombreAndTipo(String nombre, TipoEstado tipo);

}
