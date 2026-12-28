package com.cianel.prestamos.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.cianel.prestamos.domain.model.Estado;
import com.cianel.prestamos.domain.model.Prestamo;
import com.cianel.prestamos.domain.model.SolicitudPrestamo;
import com.cianel.prestamos.domain.port.out.PrestamoRepositoryPort;
import com.cianel.prestamos.domain.rule.ReglaSueldoMinimo;
import com.cianel.prestamos.domain.service.EvaluadorPrestamo;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@ExtendWith(MockitoExtension.class)
public class SolicitarPrestamoServiceTest {


    @Mock
    private PrestamoRepositoryPort repositorio;          // el doble

    @Test
    void guardaElPrestamoAprobado() {
        // Preparar
        var evaluador = new EvaluadorPrestamo(List.of(new ReglaSueldoMinimo()));
        var servicio = new SolicitarPrestamoService(evaluador, repositorio);
        var solicitud = new SolicitudPrestamo("12345678",
                new BigDecimal("2000"), new BigDecimal("1000"), false);

        when(repositorio.guardar(any(Prestamo.class)))
                .thenAnswer(llamada -> Mono.just(llamada.getArgument(0)));

        // Ejecutar y comprobar
        StepVerifier.create(servicio.solicitar(solicitud))
                .assertNext(prestamo -> assertEquals(Estado.APROBADA,
                        prestamo.evaluacion().estado()))
                .verifyComplete();

        verify(repositorio).guardar(any(Prestamo.class));
    }

    @Test
    void informaElErrorSiNoPuedeGuardar() {
        var evaluador = new EvaluadorPrestamo(List.of(new ReglaSueldoMinimo()));
        var servicio = new SolicitarPrestamoService(evaluador, repositorio);
        var solicitud = new SolicitudPrestamo("12345678",
                new BigDecimal("2000"), new BigDecimal("1000"), false);

        when(repositorio.guardar(any(Prestamo.class)))
                .thenReturn(Mono.error(new RuntimeException("BD caida")));

        StepVerifier.create(servicio.solicitar(solicitud))
                .expectError(RuntimeException.class)
                .verify();
    }


}
