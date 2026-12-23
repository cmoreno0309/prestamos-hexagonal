package com.cianel.prestamos.domain.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.cianel.prestamos.domain.model.Estado;
import com.cianel.prestamos.domain.model.Evaluacion;
import com.cianel.prestamos.domain.model.SolicitudPrestamo;
import com.cianel.prestamos.domain.rule.ReglaPrestamo;

public class EvaluadorPrestamo {


     private final List<ReglaPrestamo> reglas;

    public EvaluadorPrestamo(List<ReglaPrestamo> reglas) {
        this.reglas = reglas;
    }

    public Evaluacion evaluar(SolicitudPrestamo solicitud) {
        List<String> motivos = new ArrayList<>();

        for (ReglaPrestamo regla : reglas) {
           Optional<String> motivo = regla.evaluar(solicitud);
            if (motivo.isPresent()) {
                motivos.add(motivo.get());   // get() saca el texto
            }
        }

        if (motivos.isEmpty()) {
            return new Evaluacion(solicitud,Estado.APROBADA, motivos);
        } else {
            return new Evaluacion(solicitud,Estado.RECHAZADA, motivos);
        }

    }
}
