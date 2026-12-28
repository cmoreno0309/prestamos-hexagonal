package com.cianel.prestamos.application;

import com.cianel.prestamos.domain.model.Prestamo;
import com.cianel.prestamos.domain.port.in.ConsultarPrestamoUseCase;
import com.cianel.prestamos.domain.port.out.PrestamoRepositoryPort;

import reactor.core.publisher.Mono;

public class ConsultarPrestamoService implements ConsultarPrestamoUseCase {

    private final PrestamoRepositoryPort repositorio;

    public ConsultarPrestamoService(PrestamoRepositoryPort repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Mono<Prestamo> consultar(String id) {
        return repositorio.buscarPorId(id);
    }

}
