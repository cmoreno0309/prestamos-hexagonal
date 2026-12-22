package com.cianel.prestamos.domain.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.cianel.prestamos.domain.model.SolicitudPrestamo;

public class ReglaSueldoMaximoTest {


//En la prueba, usa un sueldo de 2000 y comprueba dos casos: monto 8000 (aprueba) y 8001 (rechaza).
private final ReglaMontoMaximo regla = new ReglaMontoMaximo();

   private SolicitudPrestamo conSueldo(String monto,String sueldo) {
        return new SolicitudPrestamo("12345678", new BigDecimal(sueldo),
                new BigDecimal(monto), false);
    }

    @Test
    void apruebaMontoIgualACuatroSueldos() {      
        assertTrue(regla.evaluar(conSueldo("8000", "2000")).isEmpty());
    }

    //isPresent - rechaza 
    @Test
    void rechazaMontoMayorACuatroSueldos() {
        assertTrue(regla.evaluar(conSueldo("8001", "2000")).isPresent());
    }


}
