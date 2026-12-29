package com.cianel.prestamos.infrastructure.adapter.in.web.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record SolicitudRequest (@NotNull @Pattern(regexp = "\\d{8}") String dni, 
                               @NotNull @Positive BigDecimal sueldoMensual,                                
                               @NotNull @Positive BigDecimal monto, 
                               @NotNull Boolean tieneDeudasVencidas) {





                                    
}
