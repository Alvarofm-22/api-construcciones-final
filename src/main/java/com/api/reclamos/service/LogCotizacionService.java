package com.api.reclamos.service;

import com.api.reclamos.Enum.TipoAccionCotizacion;
import com.api.reclamos.models.Cotizacion;
import com.api.reclamos.models.Estado;
import com.api.reclamos.models.LogCotizacion;
import com.api.reclamos.models.Usuario;
import com.api.reclamos.repository.LogCotizacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogCotizacionService {

    private final LogCotizacionRepository logRepository;

    public void registrarCambioEstado(
            Cotizacion cotizacion,
            Usuario usuario,
            Estado estadoAnterior,
            Estado estadoNuevo,
            String motivo
    ) {
        LogCotizacion log = new LogCotizacion();

        log.setCotizacion(cotizacion);
        log.setUsuario(usuario);
        log.setEstadoAnterior(estadoAnterior);
        log.setEstadoNuevo(estadoNuevo);
        log.setMotivo(motivo);
        log.setTipoAccion(TipoAccionCotizacion.CAMBIO_ESTADO);

        logRepository.save(log);
    }

    public void registrarCreacion(Cotizacion cotizacion) {
        LogCotizacion log = new LogCotizacion();

        log.setCotizacion(cotizacion);
        log.setEstadoNuevo(cotizacion.getEstado());
        log.setTipoAccion(TipoAccionCotizacion.CREACION);

        logRepository.save(log);
    }
}
