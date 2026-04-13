package com.api.reclamos.mapper;

import com.api.reclamos.DTO.UsuarioResponseDTO;
import com.api.reclamos.models.Usuario;

public class UsuarioMapper {

    public static UsuarioResponseDTO toDTO(Usuario usuario){
        return UsuarioResponseDTO.builder()
                .id(usuario.getId())
                .username(usuario.getUsername())
                .rol(usuario.getRol().getNombre())
                .nombresEmpleado(
                        usuario.getEmpleado() != null
                                ? usuario.getEmpleado().getNombres() + " " + usuario.getEmpleado().getApellidos()
                                : null
                )
                .isActive(usuario.getIsActive())
                .build();
    }
}