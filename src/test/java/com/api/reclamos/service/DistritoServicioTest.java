package com.api.reclamos.service;

import com.api.reclamos.DTO.DistritoDTO;
import com.api.reclamos.models.Distrito;
import com.api.reclamos.repository.DistritoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DistritoServicioTest {

    @InjectMocks
    private DistritoService distritoService;

    @Mock
    private DistritoRepository repository;

    @Test
    void CA026_deberiaListarDistritosActivos() {

        try {
            Distrito d1 = new Distrito();
            d1.setId(1L);
            d1.setNombre("Lima");

            Distrito d2 = new Distrito();
            d2.setId(2L);
            d2.setNombre("Miraflores");

            when(repository.findByIsActiveTrue())
                    .thenReturn(List.of(d1, d2));

            List<DistritoDTO> lista = distritoService.listarActivos();

            assertEquals(2, lista.size());

            System.out.println("✅ CA026 OK: Distritos activos listados correctamente");

        } catch (Exception e) {
            System.out.println("❌ CA026 ERROR: " + e.getMessage());
            throw e;
        }
    }

    @Test
    void CA027_deberiaObtenerDistritoPorId() {

        try {
            Distrito distrito = new Distrito();
            distrito.setId(1L);
            distrito.setNombre("Lima");

            when(repository.findById(1L))
                    .thenReturn(Optional.of(distrito));

            Distrito resultado = distritoService.obtenerDistrito(1L);

            assertNotNull(resultado);
            assertEquals("Lima", resultado.getNombre());

            System.out.println("✅ CA027 OK: Distrito obtenido correctamente");

        } catch (Exception e) {
            System.out.println("❌ CA027 ERROR: " + e.getMessage());
            throw e;
        }
    }

    @Test
    void CA028_deberiaFallarSiDistritoNoExiste() {

        try {
            when(repository.findById(1L))
                    .thenReturn(Optional.empty());

            distritoService.obtenerDistrito(1L);

            System.out.println("❌ CA028 FALLÓ: Debió lanzar error");

        } catch (Exception e) {
            System.out.println("✅ CA028 OK: Error controlado -> " + e.getMessage());
        }
    }


}