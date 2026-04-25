package com.api.reclamos.service;

import com.api.reclamos.DTO.EmpleadoDTO;
import com.api.reclamos.DTO.EmpleadoResponseDTO;
import com.api.reclamos.Enum.TipoDocumento;
import com.api.reclamos.models.Distrito;
import com.api.reclamos.models.Empleado;
import com.api.reclamos.repository.EmpleadoRepository;
import com.api.reclamos.repository.DistritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private DistritoRepository distritoRepository;

    // 📌 LISTAR TODOS
    public List<EmpleadoResponseDTO> listar() {
        return empleadoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // 🔍 BUSCAR
    public List<EmpleadoResponseDTO> buscarPorNombreOApellido(String texto) {
        return empleadoRepository
                .findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(texto, texto)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // ✅ CREAR
    public Empleado crear(EmpleadoDTO dto) {

        // 🔒 Validación extra
        if (dto.getTipoDocumento() == null) {
            throw new RuntimeException("El tipo de documento es obligatorio");
        }

        // 🔍 Validar duplicados
        empleadoRepository
                .findByDocumentoOrEmail(dto.getDocumento(), dto.getEmail())
                .ifPresent(e -> {
                    throw new RuntimeException("Ya existe un empleado con ese documento o correo");
                });

        Empleado empleado = new Empleado();
        mapToEntity(dto, empleado);

        return empleadoRepository.save(empleado);
    }

    // ✏️ ACTUALIZAR
    public Empleado actualizar(Long id, EmpleadoDTO dto) {

        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        if (dto.getTipoDocumento() == null) {
            throw new RuntimeException("El tipo de documento es obligatorio");
        }

        // 🔍 Validar duplicados (excepto el mismo)
        empleadoRepository
                .findByDocumentoOrEmail(dto.getDocumento(), dto.getEmail())
                .ifPresent(existente -> {
                    if (!existente.getId().equals(id)) {
                        throw new RuntimeException("Ya existe otro empleado con ese documento o correo");
                    }
                });

        mapToEntity(dto, empleado);

        return empleadoRepository.save(empleado);
    }

    // 🧠 MÉTODO REUTILIZABLE (LIMPIO)
    private void mapToEntity(EmpleadoDTO dto, Empleado empleado) {

        empleado.setNombres(dto.getNombres());
        empleado.setApellidos(dto.getApellidos());
        empleado.setTipoDocumento(dto.getTipoDocumento()); // 👈 CLAVE
        empleado.setDocumento(dto.getDocumento());
        empleado.setTelefono(dto.getTelefono());
        empleado.setEmail(dto.getEmail());

        // 📍 Distrito
        if (dto.getDistritoId() != null) {
            Distrito distrito = distritoRepository.findById(dto.getDistritoId())
                    .orElseThrow(() -> new RuntimeException("Distrito no encontrado"));
            empleado.setDistrito(distrito);
        } else {
            empleado.setDistrito(null);
        }
    }

    // 🔍 BUSCAR POR DOCUMENTO (DNI / RUC)
    public EmpleadoResponseDTO buscarPorDocumento(TipoDocumento tipo, String numero) {

        Empleado empleado = empleadoRepository
                .findByTipoDocumentoAndDocumento(tipo, numero)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        return toDTO(empleado);
    }

    // 🔁 ENTITY → DTO
    private EmpleadoResponseDTO toDTO(Empleado e) {
        return EmpleadoResponseDTO.builder()
                .id(e.getId())
                .nombres(e.getNombres())
                .apellidos(e.getApellidos())
                .tipoDocumento(
                        e.getTipoDocumento() != null ? e.getTipoDocumento().name() : null
                )
                .documento(e.getDocumento())
                .telefono(e.getTelefono())
                .email(e.getEmail())

                // 👇 CLAVE
                .distritoId(
                        e.getDistrito() != null ? e.getDistrito().getId() : null
                )
                .distrito(
                        e.getDistrito() != null ? e.getDistrito().getNombre() : null
                )
                .build();
    }

}