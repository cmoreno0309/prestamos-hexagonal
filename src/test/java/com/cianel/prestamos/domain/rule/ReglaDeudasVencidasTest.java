package com.cianel.prestamos.domain.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.cianel.prestamos.domain.model.SolicitudPrestamo;

public class ReglaDeudasVencidasTest {

private final ReglaDeudasVencidas regla = new ReglaDeudasVencidas();

   private SolicitudPrestamo crearSolicitud(boolean tieneDeudasVencidas) {
        return new SolicitudPrestamo("12345678", new BigDecimal(2000),
                new BigDecimal(8000), tieneDeudasVencidas);
    }

    @Test
    void apruebaSinDeudasVencidas() {      
        assertTrue(regla.evaluar(crearSolicitud(false)).isEmpty());
    }

    //isPresent - rechaza 
    @Test
    void rechazaConDeudasVencidas() {
        assertTrue(regla.evaluar(crearSolicitud(true)).isPresent());
    }


}
