package com.cianel.prestamos.application;

import java.util.UUID;
import com.cianel.prestamos.domain.model.Prestamo;
import com.cianel.prestamos.domain.model.SolicitudPrestamo;
import com.cianel.prestamos.domain.port.in.SolicitarPrestamoUseCase;
import com.cianel.prestamos.domain.port.out.PrestamoRepositoryPort;
import com.cianel.prestamos.domain.service.EvaluadorPrestamo;

import reactor.core.publisher.Mono;

public class SolicitarPrestamoService implements SolicitarPrestamoUseCase{

    private final EvaluadorPrestamo evaluador;
    private final PrestamoRepositoryPort repositorio;

    public SolicitarPrestamoService(EvaluadorPrestamo evaluador,
                                    PrestamoRepositoryPort repositorio) {
        this.evaluador = evaluador;
        this.repositorio = repositorio;
    }

    @Override
    public Mono<Prestamo> solicitar(SolicitudPrestamo solicitud) {
        // te toca: 3 pasos
        Prestamo prestamo = new Prestamo(UUID.randomUUID().toString(), evaluador.evaluar(solicitud));
        return repositorio.guardar(prestamo);
    }
}
