package com.cianel.prestamos.domain.rule;

import java.util.Optional;

import com.cianel.prestamos.domain.model.SolicitudPrestamo;

public class ReglaDeudasVencidas implements ReglaPrestamo {

    @Override
    public Optional<String> evaluar(SolicitudPrestamo solicitud) {
        if (solicitud.tieneDeudasVencidas()) {
            return Optional.of("El solicitante tiene deudas vencidas");
        }
        return Optional.empty();
    }

}
