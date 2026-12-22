package com.cianel.prestamos.domain.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.cianel.prestamos.domain.model.SolicitudPrestamo;

public class ReglaSueldoMinimoTest {

private final ReglaSueldoMinimo regla = new ReglaSueldoMinimo();

    private SolicitudPrestamo conSueldo(String sueldo) {
        return new SolicitudPrestamo("12345678", new BigDecimal(sueldo),
                new BigDecimal("1000"), false);
    }

    @Test
    void rechazaSueldoMenorAlMinimo() {
        assertTrue(regla.evaluar(conSueldo("1499")).isPresent());
    }

    @Test
    void aceptaSueldoIgualAlMinimo() {
        assertTrue(regla.evaluar(conSueldo("1500")).isEmpty());
    }

}
