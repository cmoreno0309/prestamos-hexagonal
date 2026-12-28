package com.cianel.prestamos.infrastructure.adapter.in.web;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.cianel.prestamos.domain.model.Prestamo;
import com.cianel.prestamos.domain.model.SolicitudPrestamo;
import com.cianel.prestamos.domain.port.in.SolicitarPrestamoUseCase;
import com.cianel.prestamos.infrastructure.adapter.in.web.dto.PrestamoResponse;
import com.cianel.prestamos.infrastructure.adapter.in.web.dto.SolicitudRequest;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    private final SolicitarPrestamoUseCase solicitarPrestamo;

    public PrestamoController(SolicitarPrestamoUseCase solicitarPrestamo) {
        this.solicitarPrestamo = solicitarPrestamo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<PrestamoResponse> solicitar(@RequestBody SolicitudRequest request) {
        var solicitud = new SolicitudPrestamo(request.dni(), request.sueldoMensual(),
                                              request.monto(), request.tieneDeudasVencidas());

        return solicitarPrestamo.solicitar(solicitud).map(this::aRespuesta);
    }

    private PrestamoResponse aRespuesta(Prestamo prestamo) {
        return new PrestamoResponse(prestamo.id(),
                prestamo.evaluacion().estado().name(),
                prestamo.evaluacion().motivos());
    }

}
