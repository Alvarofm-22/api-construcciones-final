package com.api.reclamos.service;

import com.api.reclamos.DTO.RolRequestDTO;
import com.api.reclamos.DTO.RolResponseDTO;
import com.api.reclamos.models.Rol;
import com.api.reclamos.repository.RolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class RolService {

    private final RolRepository rolRepository;

    // 🔄 ENTITY → DTO
    public static RolResponseDTO toDTO(Rol rol) {
        return RolResponseDTO.builder()
                .id(rol.getId())
                .nombre(rol.getNombre())
                .build();
    }

    // 🔹 LISTAR
    public List<RolResponseDTO> listar() {
        return rolRepository.findAll()
                .stream()
                .map(RolService::toDTO)
                .toList();
    }

    // 🔹 BUSCAR
    public List<RolResponseDTO> buscar(String texto) {
        return rolRepository.findByNombreContainingIgnoreCase(texto)
                .stream()
                .map(RolService::toDTO)
                .toList();
    }

    // 🔹 REGISTRAR
    public RolResponseDTO registrarRol(RolRequestDTO dto) {

        if (rolRepository.findByNombre(dto.getNombre()).isPresent()) {
            throw new RuntimeException("El rol ya existe");
        }

        Rol rol = new Rol();
        rol.setNombre(dto.getNombre());
        rol.setDescripcion(dto.getDescripcion());

        Rol guardado = rolRepository.save(rol);

        return toDTO(guardado);
    }

    // 🔹 ACTUALIZAR
    public RolResponseDTO actualizar(Long id, RolRequestDTO dto) {

        Rol rol = rolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        // validar duplicado
        rolRepository.findByNombre(dto.getNombre())
                .ifPresent(r -> {
                    if (!r.getId().equals(id)) {
                        throw new RuntimeException("El rol ya existe");
                    }
                });

        rol.setNombre(dto.getNombre());
        rol.setDescripcion(dto.getDescripcion());

        Rol actualizado = rolRepository.save(rol);

        return toDTO(actualizado);
    }
}