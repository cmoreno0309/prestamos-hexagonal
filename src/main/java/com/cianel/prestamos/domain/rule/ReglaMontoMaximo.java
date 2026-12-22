package com.cianel.prestamos.domain.rule;

import java.math.BigDecimal;
import java.util.Optional;

import com.cianel.prestamos.domain.model.SolicitudPrestamo;

public class ReglaMontoMaximo implements ReglaPrestamo {


     private static final BigDecimal FACTOR = new BigDecimal("4");

    @Override
    public Optional<String> evaluar(SolicitudPrestamo solicitud) {

        BigDecimal maximo = solicitud.sueldoMensual().multiply(FACTOR);
  
        if (solicitud.monto().compareTo(maximo) > 0) {
            
            return Optional.of("El monto solicitado excede el límite permitido");
        }
        return Optional.empty();
    }



}
