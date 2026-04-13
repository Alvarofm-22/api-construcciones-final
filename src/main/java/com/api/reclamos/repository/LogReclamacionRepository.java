package com.api.reclamos.repository;

import com.api.reclamos.models.LogReclamacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogReclamacionRepository extends JpaRepository<LogReclamacion, Long> {
}