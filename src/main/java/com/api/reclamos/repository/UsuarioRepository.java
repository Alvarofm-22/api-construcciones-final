package com.api.reclamos.repository;

import com.api.reclamos.models.Usuario;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @EntityGraph(attributePaths = {"rol", "empleado"})
    Optional<Usuario> findByUsername(String username);

    List<Usuario> findByUsernameContainingIgnoreCase(String texto);
}
