package com.cianel.prestamos.domain.rule;

import java.util.Optional;

import com.cianel.prestamos.domain.model.SolicitudPrestamo;

public interface ReglaPrestamo {

    // vacío = cumple; con texto = motivo del rechazo
    Optional<String> evaluar(SolicitudPrestamo solicitud);
}
