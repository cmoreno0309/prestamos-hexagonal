package com.cianel.prestamos.domain.port.out;

import com.cianel.prestamos.domain.model.Prestamo;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface  PrestamoRepositoryPort {

    Mono<Prestamo> guardar(Prestamo prestamo);

    Mono<Prestamo> buscarPorId(String id);

    Flux<Prestamo> listarTodos();
    
}
