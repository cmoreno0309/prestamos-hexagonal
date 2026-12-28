package com.cianel.prestamos.infrastructure.adapter.in.web.dto;

import java.math.BigDecimal;

public record SolicitudRequest (String dni, BigDecimal sueldoMensual,
                                BigDecimal monto, boolean tieneDeudasVencidas) {

}
