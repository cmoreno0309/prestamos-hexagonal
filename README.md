# Préstamos hexagonal

API reactiva que evalúa solicitudes de préstamo personal. Es un proyecto de práctica para aplicar arquitectura hexagonal, el patrón Strategy y programación reactiva. Las reglas de negocio son inventadas y no corresponden a ningún banco.

## Tecnologías

- Java 17
- Spring Boot con WebFlux
- Jakarta Validation
- JUnit 5, Mockito y StepVerifier
- Maven

## Reglas de evaluación

| Regla | Condición para aprobar |
|---|---|
| Sueldo mínimo | El sueldo mensual es de S/1,500 o más |
| Monto máximo | El monto no supera 4 sueldos mensuales |
| Deudas | No tiene deudas vencidas |

Si una solicitud no cumple varias reglas, la respuesta incluye todos los motivos.

## Arquitectura

```
com.cianel.prestamos
├── domain            Reglas y modelo, sin dependencias de Spring
│   ├── model
│   ├── rule          Una clase por regla (Strategy)
│   ├── service       Evaluador
│   └── port
│       ├── in        Lo que la aplicación ofrece
│       └── out       Lo que la aplicación necesita
├── application       Casos de uso
└── infrastructure
    ├── adapter
    │   ├── in/web    Controlador REST y DTO
    │   └── out       Repositorio en memoria
    └── config        Creación de los beans
```

Los casos de uso dependen de interfaces (puertos). Así, el repositorio en memoria se puede reemplazar por una base de datos sin cambiar las reglas ni los casos de uso.

## Cómo ejecutar

```bash
mvn test              # pruebas
mvn spring-boot:run   # levanta la API en http://localhost:8080
```

## Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/prestamos` | Evalúa y registra una solicitud |
| GET | `/prestamos/{id}` | Consulta un préstamo (404 si no existe) |
| GET | `/prestamos` | Lista todos los préstamos |

### Ejemplo

Solicitud:

```json
{
  "dni": "12345678",
  "sueldoMensual": 2000,
  "monto": 9000,
  "tieneDeudasVencidas": false
}
```

Respuesta `201 Created` (el `id` se genera en cada solicitud):

```json
{
  "id": "3ace40c7-ec1b-4e7f-9816-ddc9a9d1c40f",
  "estado": "RECHAZADA",
  "motivos": ["El monto solicitado excede el límite permitido"]
}
```

Los datos mal formados (DNI que no tenga 8 dígitos, montos menores o iguales a cero o campos ausentes) responden `400 Bad Request`.

## Limitaciones y próximos pasos

Los préstamos se guardan en memoria y se pierden al reiniciar. Pendiente:

- [ ] Base de datos SQL con R2DBC
- [ ] Docker y Kubernetes
- [ ] Pipeline en Azure DevOps
- [ ] Despliegue en Azure