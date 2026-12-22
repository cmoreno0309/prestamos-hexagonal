package com.cianel.prestamos.domain.model;

import java.math.BigDecimal;

public record SolicitudPrestamo (String dni, BigDecimal sueldoMensual,
                                BigDecimal monto, boolean tieneDeudasVencidas){

}
