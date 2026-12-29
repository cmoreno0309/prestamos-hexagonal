package com.cianel.prestamos.infrastructure.adapter.in.web;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.cianel.prestamos.domain.model.Prestamo;
import com.cianel.prestamos.domain.model.SolicitudPrestamo;
import com.cianel.prestamos.domain.port.in.ConsultarPrestamoUseCase;
import com.cianel.prestamos.domain.port.in.ListarPrestamosUseCase;
import com.cianel.prestamos.domain.port.in.SolicitarPrestamoUseCase;
import com.cianel.prestamos.infrastructure.adapter.in.web.dto.PrestamoResponse;
import com.cianel.prestamos.infrastructure.adapter.in.web.dto.SolicitudRequest;

import jakarta.validation.Valid;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    private final SolicitarPrestamoUseCase solicitarPrestamo;
    private final ConsultarPrestamoUseCase consultarPrestamo;
    private final ListarPrestamosUseCase listarPrestamos;

    public PrestamoController(SolicitarPrestamoUseCase solicitarPrestamo, ConsultarPrestamoUseCase consultarPrestamo, ListarPrestamosUseCase listarPrestamos) {
        this.solicitarPrestamo = solicitarPrestamo;
        this.consultarPrestamo = consultarPrestamo;
        this.listarPrestamos = listarPrestamos;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<PrestamoResponse> solicitar(@Valid @RequestBody SolicitudRequest request) {
        var solicitud = new SolicitudPrestamo(request.dni(), request.sueldoMensual(),
                                              request.monto(), request.tieneDeudasVencidas());

        return solicitarPrestamo.solicitar(solicitud).map(this::aRespuesta);
    }

    private PrestamoResponse aRespuesta(Prestamo prestamo) {
        return new PrestamoResponse(prestamo.id(),
                prestamo.evaluacion().estado().name(),
                prestamo.evaluacion().motivos());
    }

    @GetMapping("/{id}")
    public Mono<PrestamoResponse> consultar(@PathVariable String id) {
   
        return consultarPrestamo.consultar(id)
                .map(this::aRespuesta)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }

    @GetMapping
    public Flux<PrestamoResponse> listar() {
        return listarPrestamos.listarTodos()
                .map(this::aRespuesta);
    }

}
