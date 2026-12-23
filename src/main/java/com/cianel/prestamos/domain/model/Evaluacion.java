package com.cianel.prestamos.domain.model;

import java.util.List;


public record Evaluacion(SolicitudPrestamo solicitud, Estado estado,
                         List<String> motivos) {}


