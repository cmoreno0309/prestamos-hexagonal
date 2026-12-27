package com.cianel.prestamos.domain.port.in;

import com.cianel.prestamos.domain.model.Prestamo;
import com.cianel.prestamos.domain.model.SolicitudPrestamo;

import reactor.core.publisher.Mono;

public interface SolicitarPrestamoUseCase {

    Mono<Prestamo> solicitar(SolicitudPrestamo solicitud);
}
