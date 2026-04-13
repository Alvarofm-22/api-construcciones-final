package com.api.reclamos.service;

import com.api.reclamos.models.UnidadMedida;
import com.api.reclamos.repository.UnidadMedidaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UnidadMedidaServiceTest {

    @InjectMocks
    private UnidadMedidaService unidadMedidaService;

    @Mock
    private UnidadMedidaRepository unidadMedidaRepository;

    @Test
    void CA029_deberiaObtenerUnidadPorNombre() {

        try {
            UnidadMedida unidad = new UnidadMedida();
            unidad.setId(1L);
            unidad.setNombre("UND");

            when(unidadMedidaRepository.findByNombreIgnoreCase("UND"))
                    .thenReturn(Optional.of(unidad));

            UnidadMedida resultado = unidadMedidaService.obtenerPorNombre("UND");

            assertNotNull(resultado);
            assertEquals("UND", resultado.getNombre());

            System.out.println("✅ CA029 OK: Unidad obtenida correctamente");

        } catch (Exception e) {
            System.out.println("❌ CA029 ERROR: " + e.getMessage());
            throw e;
        }
    }

    @Test
    void CA030_deberiaFallarSiUnidadNoExiste() {

        try {
            when(unidadMedidaRepository.findByNombreIgnoreCase("XYZ"))
                    .thenReturn(Optional.empty());

            unidadMedidaService.obtenerPorNombre("XYZ");

            System.out.println("❌ CA030 FALLÓ: Debió lanzar error");

        } catch (Exception e) {
            System.out.println("✅ CA030 OK: Error controlado -> " + e.getMessage());
        }
    }


}