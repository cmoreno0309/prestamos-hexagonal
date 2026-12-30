package com.cianel.prestamos.infrastructure.adapter.out;

import java.math.BigDecimal;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;


@Table("prestamo")
public record  PrestamoEntity( 
        @Id String id,
        String dni,
        @Column("sueldo_mensual") BigDecimal sueldoMensual,
        BigDecimal monto,
        @Column("tiene_deudas") boolean tieneDeudas,
        String estado,
        String motivos) {
}
