package com.cianel.prestamos.domain.port.in;

import com.cianel.prestamos.domain.model.Prestamo;
import reactor.core.publisher.Mono;

public interface ConsultarPrestamoUseCase {

    Mono<Prestamo> consultar(String id);

}
