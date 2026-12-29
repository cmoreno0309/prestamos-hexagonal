package com.cianel.prestamos.infrastructure.adapter.out;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

import com.cianel.prestamos.domain.model.Prestamo;
import com.cianel.prestamos.domain.port.out.PrestamoRepositoryPort;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class PrestamoMemoriaAdapter implements PrestamoRepositoryPort {

    private final Map<String, Prestamo> prestamos = new ConcurrentHashMap<>();

    @Override
    public Mono<Prestamo> guardar(Prestamo prestamo) {
        prestamos.put(prestamo.id(), prestamo);
        return Mono.just(prestamo);
    }


    @Override
    public Mono<Prestamo> buscarPorId(String id) {
        Prestamo prestamo = prestamos.get(id);
        return Mono.justOrEmpty(prestamo);
    }


    @Override
    public Flux<Prestamo> listarTodos() {
        return Flux.fromIterable(prestamos.values());
    }

}
