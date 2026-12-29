package com.cianel.prestamos.domain.port.in;

import com.cianel.prestamos.domain.model.Prestamo;

import reactor.core.publisher.Flux;

public interface ListarPrestamosUseCase {

    Flux<Prestamo> listarTodos();

}
