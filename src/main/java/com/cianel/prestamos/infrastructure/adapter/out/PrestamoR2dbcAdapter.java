package com.cianel.prestamos.infrastructure.adapter.out;

import java.util.List;

import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;
import org.springframework.stereotype.Component;

import com.cianel.prestamos.domain.model.Estado;
import com.cianel.prestamos.domain.model.Evaluacion;
import com.cianel.prestamos.domain.model.Prestamo;
import com.cianel.prestamos.domain.model.SolicitudPrestamo;
import com.cianel.prestamos.domain.port.out.PrestamoRepositoryPort;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class PrestamoR2dbcAdapter implements PrestamoRepositoryPort {

    private final R2dbcEntityTemplate template;

    public PrestamoR2dbcAdapter(R2dbcEntityTemplate template) {
        this.template = template;
    }

    @Override
    public Mono<Prestamo> guardar(Prestamo prestamo) {
       return template.insert(aEntidad(prestamo)).thenReturn(prestamo);
    }

    @Override
    public Mono<Prestamo> buscarPorId(String id) {
        return template.selectOne(Query.query(Criteria.where("id").is(id)),
                        PrestamoEntity.class)
                .map(this::aDominio);
    }

    @Override
    public Flux<Prestamo> listarTodos() {
        return template.select(Query.empty(), PrestamoEntity.class)
                .map(this::aDominio);
    }

    private PrestamoEntity aEntidad(Prestamo p) {
        var s = p.evaluacion().solicitud();
        return new PrestamoEntity(p.id(), s.dni(), s.sueldoMensual(), s.monto(),
                s.tieneDeudasVencidas(), p.evaluacion().estado().name(),
                String.join("|", p.evaluacion().motivos()));
    }

    private Prestamo aDominio(PrestamoEntity e) {
        var solicitud = new SolicitudPrestamo(e.dni(), e.sueldoMensual(),
                e.monto(), e.tieneDeudas());
        List<String> motivos = e.motivos().isEmpty()
                ? List.of()
                : List.of(e.motivos().split("\\|"));
        return new Prestamo(e.id(),
                new Evaluacion(solicitud, Estado.valueOf(e.estado()), motivos));
    }


}
