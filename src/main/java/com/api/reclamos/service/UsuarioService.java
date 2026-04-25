package com.api.reclamos.service;

import com.api.reclamos.DTO.LoginDTO;
import com.api.reclamos.DTO.UsuarioRegistroDTO;
import com.api.reclamos.DTO.UsuarioResponseDTO;
import com.api.reclamos.mapper.UsuarioMapper;
import com.api.reclamos.models.Empleado;
import com.api.reclamos.models.Rol;
import com.api.reclamos.models.Usuario;
import com.api.reclamos.repository.EmpleadoRepository;
import com.api.reclamos.repository.RolRepository;
import com.api.reclamos.repository.UsuarioRepository;
import com.api.reclamos.security.JwtService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final EmpleadoRepository empleadoRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Value("${JWT_SECRET}")
    private String jwtSecret;

    @Value("${JWT_EXPIRATION:3600000}")
    private long jwtExpirationMs;

    // REGISTRAR USUARIO
    public UsuarioResponseDTO registrarUsuario(UsuarioRegistroDTO dto){

        // Validar username único
        if(usuarioRepository.findByUsername(dto.getUsername()).isPresent()){
            throw new RuntimeException("El username ya existe");
        }

        // Buscar rol
        Rol rol = rolRepository.findById(dto.getRolId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        // Crear usuario
        Usuario usuario = new Usuario();
        usuario.setUsername(dto.getUsername());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        usuario.setRol(rol);
        usuario.setIsActive(true);

        // Asignar empleado (opcional)
        if (dto.getEmpleadoId() != null) {
            Empleado empleado = empleadoRepository.findById(dto.getEmpleadoId())
                    .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

            usuario.setEmpleado(empleado);
        }

        // Guardar
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        // ⚠ IMPORTANTE:
        // Como EntityGraph solo aplica al find, aquí no afecta,
        // pero no hay problema porque ya tienes los datos cargados en memoria

        return UsuarioMapper.toDTO(usuarioGuardado);
    }

    // LOGIN (usa EntityGraph automáticamente)
    public UsuarioResponseDTO login(LoginDTO dto){

        Usuario usuario = usuarioRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("USUARIO NO ENCONTRADO"));

        if(!passwordEncoder.matches(dto.getPassword(), usuario.getPassword())){
            throw new RuntimeException("CONTRASEÑA INCORRECTA");
        }

        if(!usuario.getIsActive()){
            throw new RuntimeException("USUARIO INACTIVO");
        }

        String token = jwtService.generarToken(usuario.getUsername(), usuario.getRol().getNombre());

        UsuarioResponseDTO response = UsuarioMapper.toDTO(usuario);
        response.setToken(token);
        return response;
    }

    public List<UsuarioResponseDTO> listar(){
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioMapper::toDTO)
                .toList();
    }

    public List<UsuarioResponseDTO> buscar(String texto){
        return usuarioRepository.findByUsernameContainingIgnoreCase(texto)
                .stream()
                .map(UsuarioMapper::toDTO)
                .toList();
    }

    public UsuarioResponseDTO actualizarEstado(Long id, Boolean activo){
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setIsActive(activo);

        return UsuarioMapper.toDTO(usuarioRepository.save(usuario));
    }
}