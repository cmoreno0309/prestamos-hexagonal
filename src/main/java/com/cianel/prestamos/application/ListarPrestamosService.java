package com.cianel.prestamos.application;

import com.cianel.prestamos.domain.model.Prestamo;
import com.cianel.prestamos.domain.port.in.ListarPrestamosUseCase;
import com.cianel.prestamos.domain.port.out.PrestamoRepositoryPort;

import reactor.core.publisher.Flux;

public class ListarPrestamosService implements ListarPrestamosUseCase {

    private final PrestamoRepositoryPort repositorio;

    public ListarPrestamosService(PrestamoRepositoryPort repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Flux<Prestamo> listarTodos() {
        return repositorio.listarTodos();
    }

}
