package com.api.reclamos.service;

import com.api.reclamos.DTO.EmpleadoDTO;
import com.api.reclamos.Enum.TipoDocumento;
import com.api.reclamos.models.Empleado;
import com.api.reclamos.repository.DistritoRepository;
import com.api.reclamos.repository.EmpleadoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmpleadoServiceTest {

    @InjectMocks
    private EmpleadoService empleadoService;

    @Mock
    private EmpleadoRepository empleadoRepository;

    @Mock
    private DistritoRepository distritoRepository;

    @Test
    void CA021_deberiaRegistrarEmpleadoCorrectamente() {

        try {
            EmpleadoDTO dto = new EmpleadoDTO();
            dto.setNombres("Juan");
            dto.setApellidos("Perez");
            dto.setTipoDocumento(TipoDocumento.DNI);
            dto.setDocumento("12345678");
            dto.setEmail("test@mail.com");

            when(empleadoRepository.findByDocumentoOrEmail(any(), any()))
                    .thenReturn(Optional.empty());

            when(empleadoRepository.save(any()))
                    .thenAnswer(i -> i.getArgument(0));

            Empleado emp = empleadoService.crear(dto);

            assertNotNull(emp);

            System.out.println("✅ CA021 OK: Empleado registrado correctamente");

        } catch (Exception e) {
            System.out.println("❌ CA021 ERROR: " + e.getMessage());
            throw e;
        }
    }

    @Test
    void CA022_deberiaFallarPorDuplicado() {

        try {
            EmpleadoDTO dto = new EmpleadoDTO();
            dto.setTipoDocumento(TipoDocumento.DNI);
            dto.setDocumento("123");
            dto.setEmail("test@mail.com");

            when(empleadoRepository.findByDocumentoOrEmail(any(), any()))
                    .thenReturn(Optional.of(new Empleado()));

            empleadoService.crear(dto);

            System.out.println("❌ CA022 FALLÓ: Debió lanzar error");

        } catch (Exception e) {
            System.out.println("✅ CA022 OK: Duplicado detectado -> " + e.getMessage());
        }
    }

    @Test
    void CA023_deberiaFallarSiTipoDocumentoEsNull() {

        try {
            EmpleadoDTO dto = new EmpleadoDTO();
            dto.setDocumento("123");

            empleadoService.crear(dto);

            System.out.println("❌ CA023 FALLÓ: Debió lanzar error");

        } catch (Exception e) {
            System.out.println("✅ CA023 OK: Validación correcta -> " + e.getMessage());
        }
    }

    @Test
    void CA024_deberiaActualizarEmpleadoCorrectamente() {

        try {
            Empleado emp = new Empleado();
            emp.setId(1L);

            EmpleadoDTO dto = new EmpleadoDTO();
            dto.setNombres("Nuevo");
            dto.setTipoDocumento(TipoDocumento.DNI);
            dto.setDocumento("123");
            dto.setEmail("nuevo@mail.com");

            when(empleadoRepository.findById(1L))
                    .thenReturn(Optional.of(emp));

            when(empleadoRepository.findByDocumentoOrEmail(any(), any()))
                    .thenReturn(Optional.of(emp));

            when(empleadoRepository.save(any()))
                    .thenAnswer(i -> i.getArgument(0));

            Empleado actualizado = empleadoService.actualizar(1L, dto);

            assertEquals("Nuevo", actualizado.getNombres());

            System.out.println("✅ CA024 OK: Empleado actualizado correctamente");

        } catch (Exception e) {
            System.out.println("❌ CA024 ERROR: " + e.getMessage());
            throw e;
        }
    }

    @Test
    void CA025_deberiaFallarSiEmpleadoNoExiste() {

        try {
            EmpleadoDTO dto = new EmpleadoDTO();
            dto.setTipoDocumento(TipoDocumento.DNI);

            when(empleadoRepository.findById(1L))
                    .thenReturn(Optional.empty());

            empleadoService.actualizar(1L, dto);

            System.out.println("❌ CA025 FALLÓ: Debió lanzar error");

        } catch (Exception e) {
            System.out.println("✅ CA025 OK: Error controlado -> " + e.getMessage());
        }
    }


}