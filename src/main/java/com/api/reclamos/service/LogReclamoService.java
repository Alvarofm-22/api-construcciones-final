package com.api.reclamos.service;

import com.api.reclamos.Enum.TipoAccionReclamo;
import com.api.reclamos.models.*;
import com.api.reclamos.repository.LogReclamacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
@Transactional
public class LogReclamoService {

    private final LogReclamacionRepository logRepository;

    // =========================
    // CREACIÓN
    // =========================
    public void registrarCreacion(LibroReclamaciones reclamo) {

        LogReclamacion log = new LogReclamacion();
        log.setReclamo(reclamo);
        log.setUsuario(null);
        log.setEstadoAnterior(null);
        log.setEstadoNuevo(reclamo.getEstado());
        log.setMotivo("Registro inicial del reclamo");
        log.setTipoAccion(TipoAccionReclamo.CREACION);

        logRepository.save(log);
    }

    // =========================
    // CAMBIO DE ESTADO
    // =========================
    public void registrarCambioEstado(
            LibroReclamaciones reclamo,
            Usuario usuario,
            Estado estadoAnterior,
            Estado estadoNuevo,
            String motivo
    ) {

        LogReclamacion log = new LogReclamacion();
        log.setReclamo(reclamo);
        log.setUsuario(usuario);
        log.setEstadoAnterior(estadoAnterior);
        log.setEstadoNuevo(estadoNuevo);
        log.setMotivo(motivo);
        log.setTipoAccion(TipoAccionReclamo.CAMBIO_ESTADO);

        logRepository.save(log);
    }

    // =========================
    // ATENCIÓN (cuando alguien revisa el reclamo)
    // =========================
    public void registrarAtencion(
            LibroReclamaciones reclamo,
            Usuario usuario,
            String motivo
    ) {

        LogReclamacion log = new LogReclamacion();
        log.setReclamo(reclamo);
        log.setUsuario(usuario);
        log.setEstadoAnterior(reclamo.getEstado());
        log.setEstadoNuevo(reclamo.getEstado());
        log.setMotivo(motivo != null ? motivo : "Reclamo atendido");
        log.setTipoAccion(TipoAccionReclamo.ATENCION);

        logRepository.save(log);
    }

    // =========================
    // RESPUESTA AL CLIENTE
    // =========================
    public void registrarRespuestaCliente(
            LibroReclamaciones reclamo,
            Usuario usuario,
            String motivo
    ) {

        LogReclamacion log = new LogReclamacion();
        log.setReclamo(reclamo);
        log.setUsuario(usuario);
        log.setEstadoAnterior(reclamo.getEstado());
        log.setEstadoNuevo(reclamo.getEstado());
        log.setMotivo(motivo != null ? motivo : "Respuesta enviada al cliente");
        log.setTipoAccion(TipoAccionReclamo.RESPUESTA_CLIENTE);

        logRepository.save(log);
    }

    // =========================
    // CIERRE
    // =========================
    public void registrarCierre(
            LibroReclamaciones reclamo,
            Usuario usuario,
            String motivo
    ) {

        LogReclamacion log = new LogReclamacion();
        log.setReclamo(reclamo);
        log.setUsuario(usuario);
        log.setEstadoAnterior(reclamo.getEstado());
        log.setEstadoNuevo(reclamo.getEstado());
        log.setMotivo(motivo != null ? motivo : "Reclamo cerrado");
        log.setTipoAccion(TipoAccionReclamo.CIERRE);

        logRepository.save(log);
    }
}