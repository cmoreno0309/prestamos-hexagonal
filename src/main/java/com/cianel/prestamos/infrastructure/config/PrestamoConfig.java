package com.cianel.prestamos.infrastructure.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cianel.prestamos.application.ConsultarPrestamoService;
import com.cianel.prestamos.application.ListarPrestamosService;
import com.cianel.prestamos.application.SolicitarPrestamoService;
import com.cianel.prestamos.domain.port.in.ConsultarPrestamoUseCase;
import com.cianel.prestamos.domain.port.in.ListarPrestamosUseCase;
import com.cianel.prestamos.domain.port.in.SolicitarPrestamoUseCase;
import com.cianel.prestamos.domain.port.out.PrestamoRepositoryPort;
import com.cianel.prestamos.domain.rule.ReglaDeudasVencidas;
import com.cianel.prestamos.domain.rule.ReglaMontoMaximo;
import com.cianel.prestamos.domain.rule.ReglaSueldoMinimo;
import com.cianel.prestamos.domain.service.EvaluadorPrestamo;

@Configuration
public class PrestamoConfig {
       
    @Bean
    EvaluadorPrestamo evaluadorPrestamo() {
        return new EvaluadorPrestamo(List.of(
                new ReglaSueldoMinimo(),
                new ReglaMontoMaximo(),
                new ReglaDeudasVencidas()));
    }

    @Bean
    SolicitarPrestamoUseCase solicitarPrestamo(EvaluadorPrestamo evaluador,
                                               PrestamoRepositoryPort repositorio) {
        return new SolicitarPrestamoService(evaluador, repositorio);
    }

    @Bean
    ConsultarPrestamoUseCase consultarPrestamo(PrestamoRepositoryPort repositorio) {
        return new ConsultarPrestamoService(repositorio);
    }

    @Bean
    ListarPrestamosUseCase listarPrestamos(PrestamoRepositoryPort repositorio) {
        return new ListarPrestamosService(repositorio);
    }

}
