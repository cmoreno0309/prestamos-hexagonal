package com.cianel.prestamos.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.cianel.prestamos.domain.model.Estado;
import com.cianel.prestamos.domain.model.Evaluacion;
import com.cianel.prestamos.domain.model.SolicitudPrestamo;
import com.cianel.prestamos.domain.rule.ReglaDeudasVencidas;
import com.cianel.prestamos.domain.rule.ReglaMontoMaximo;
import com.cianel.prestamos.domain.rule.ReglaSueldoMinimo;

public class EvaluadorPrestamoTest {

    private final EvaluadorPrestamo evaluador = new EvaluadorPrestamo(List.of(
            new ReglaSueldoMinimo(),
            new ReglaMontoMaximo(),
            new ReglaDeudasVencidas()));

    private SolicitudPrestamo crearSolicitud(String sueldo, String monto, boolean deudas) {
        return new SolicitudPrestamo("12345678", new BigDecimal(sueldo),
                new BigDecimal(monto), deudas);
    }

    @Test
    void apruebaCuandoCumpleTodasLasReglas() {
        Evaluacion evaluacion = evaluador.evaluar(crearSolicitud("2000", "8000", false));

        assertEquals(Estado.APROBADA, evaluacion.estado());
        assertTrue(evaluacion.motivos().isEmpty());
    }

    @Test
    void rechazaConTodosLosMotivos() {
        Evaluacion evaluacion = evaluador.evaluar(crearSolicitud("1000", "8000", true));

        assertEquals(Estado.RECHAZADA, evaluacion.estado());
        assertEquals(3, evaluacion.motivos().size());
    }

}
