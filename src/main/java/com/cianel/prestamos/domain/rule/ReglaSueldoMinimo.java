package com.cianel.prestamos.domain.rule;

import java.math.BigDecimal;
import java.util.Optional;

import com.cianel.prestamos.domain.model.SolicitudPrestamo;

public class ReglaSueldoMinimo implements ReglaPrestamo {


    private static final BigDecimal MINIMO = new BigDecimal("1500");

    @Override
    public Optional<String> evaluar(SolicitudPrestamo solicitud) {
        if (solicitud.sueldoMensual().compareTo(MINIMO) < 0) {
            return Optional.of("El sueldo es menor a S/1,500");
        }
        return Optional.empty();
    }
}
