package com.cianel.prestamos.infrastructure.adapter.in.web.dto;

import java.util.List;

public record PrestamoResponse(String id,String estado, List<String> motivos) {

}
