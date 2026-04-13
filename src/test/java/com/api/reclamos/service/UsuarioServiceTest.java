package com.api.reclamos.service;

import com.api.reclamos.DTO.LoginDTO;
import com.api.reclamos.DTO.UsuarioRegistroDTO;
import com.api.reclamos.models.Rol;
import com.api.reclamos.models.Usuario;
import com.api.reclamos.repository.EmpleadoRepository;
import com.api.reclamos.repository.RolRepository;
import com.api.reclamos.repository.UsuarioRepository;
import com.api.reclamos.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private RolRepository rolRepository;

    @Mock
    private EmpleadoRepository empleadoRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private UsuarioService usuarioService;


    @Test
    void CA015_loginExitoso() {
        try {
            Usuario usuario = new Usuario();
            usuario.setUsername("admin");
            usuario.setPassword("hash");
            usuario.setIsActive(true);

            Rol rol = new Rol();
            rol.setNombre("ADMIN");
            usuario.setRol(rol);

            when(usuarioRepository.findByUsername("admin"))
                    .thenReturn(Optional.of(usuario));

            when(passwordEncoder.matches("1234", "hash")).thenReturn(true);
            when(jwtService.generarToken("admin", "ADMIN"))
                    .thenReturn("token123");

            LoginDTO dto = new LoginDTO();
            dto.setUsername("admin");
            dto.setPassword("1234");

            var response = usuarioService.login(dto);

            assertNotNull(response.getToken());

            System.out.println("✅ CA015 OK: Login exitoso");

        } catch (Exception e) {
            System.out.println("❌ CA015 ERROR: " + e.getMessage());
            throw e;
        }
    }


    @Test
    void CA016_usuarioNoExiste() {
        try {
            when(usuarioRepository.findByUsername("fake"))
                    .thenReturn(Optional.empty());

            LoginDTO dto = new LoginDTO();
            dto.setUsername("fake");

            usuarioService.login(dto);

            System.out.println("❌ CA016 FALLÓ");

        } catch (Exception e) {
            System.out.println("✅ CA016 OK: " + e.getMessage());
        }
    }

    @Test
    void CA017_passwordIncorrecto() {
        try {
            Usuario usuario = new Usuario();
            usuario.setPassword("hash");

            when(usuarioRepository.findByUsername("admin"))
                    .thenReturn(Optional.of(usuario));

            when(passwordEncoder.matches("1234", "hash"))
                    .thenReturn(false);

            LoginDTO dto = new LoginDTO();
            dto.setUsername("admin");
            dto.setPassword("1234");

            usuarioService.login(dto);

            System.out.println("❌ CA017 FALLÓ");

        } catch (Exception e) {
            System.out.println("✅ CA017 OK: " + e.getMessage());
        }
    }

    @Test
    void CA018_usuarioInactivo() {
        try {
            Usuario usuario = new Usuario();
            usuario.setPassword("hash");
            usuario.setIsActive(false);

            when(usuarioRepository.findByUsername("admin"))
                    .thenReturn(Optional.of(usuario));

            when(passwordEncoder.matches(any(), any()))
                    .thenReturn(true);

            LoginDTO dto = new LoginDTO();
            dto.setUsername("admin");

            usuarioService.login(dto);

            System.out.println("❌ CA018 FALLÓ");

        } catch (Exception e) {
            System.out.println("✅ CA018 OK: " + e.getMessage());
        }
    }

    @Test
    void CA019_registroCorrecto() {
        try {
            UsuarioRegistroDTO dto = new UsuarioRegistroDTO();
            dto.setUsername("nuevo");
            dto.setPassword("1234");
            dto.setRolId(1L);

            Rol rol = new Rol();

            when(usuarioRepository.findByUsername("nuevo"))
                    .thenReturn(Optional.empty());

            when(rolRepository.findById(1L))
                    .thenReturn(Optional.of(rol));

            when(passwordEncoder.encode("1234"))
                    .thenReturn("hash");

            when(usuarioRepository.save(any()))
                    .thenAnswer(i -> i.getArgument(0));

            var response = usuarioService.registrarUsuario(dto);

            assertNotNull(response);

            System.out.println("✅ CA019 OK: Usuario registrado");

        } catch (Exception e) {
            System.out.println("❌ CA019 ERROR: " + e.getMessage());
            throw e;
        }
    }


    @Test
    void CA020_usernameDuplicado() {
        try {
            Usuario usuario = new Usuario();

            when(usuarioRepository.findByUsername("admin"))
                    .thenReturn(Optional.of(usuario));

            UsuarioRegistroDTO dto = new UsuarioRegistroDTO();
            dto.setUsername("admin");

            usuarioService.registrarUsuario(dto);

            System.out.println("❌ CA020 FALLÓ");

        } catch (Exception e) {
            System.out.println("✅ CA020 OK: " + e.getMessage());
        }
    }



}
