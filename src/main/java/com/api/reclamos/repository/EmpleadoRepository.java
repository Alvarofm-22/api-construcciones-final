package com.api.reclamos.repository;

import com.api.reclamos.Enum.TipoDocumento;
import com.api.reclamos.models.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {


    List<Empleado> findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(String nombres, String apellidos);
    Optional<Empleado> findByDocumentoOrEmail(String documento, String email);
    Optional<Empleado> findByTipoDocumentoAndDocumento(TipoDocumento tipoDocumento,String documento);

}
