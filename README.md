# Préstamos hexagonal

API reactiva que evalúa solicitudes de préstamo personal. Es un proyecto de práctica para aplicar arquitectura hexagonal, el patrón Strategy y programación reactiva. Las reglas de negocio son inventadas y no corresponden a ningún banco.

## Tecnologías

- Java 17
- Spring Boot con WebFlux
- SQL Server 2022 con R2DBC
- Docker Compose (base de datos local)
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
    │   └── out       Persistencia con R2DBC
    └── config        Creación de los beans
```

Los casos de uso dependen de interfaces (puertos). Así, se puede cambiar la persistencia sin tocar las reglas ni los casos de uso: el proyecto empezó guardando en memoria y pasó a SQL Server reemplazando solo el adaptador de salida.

## Cómo ejecutar

Requisitos: Java 17, Maven y Docker.

1. Crea un archivo `.env` en la raíz del proyecto (no se sube a Git). La contraseña necesita al menos 8 caracteres, con mayúsculas, minúsculas y números:

```
DB_PASSWORD=tu_contraseña
```

2. Levanta SQL Server y espera unos 30 segundos:

```bash
docker compose up -d
```

3. Crea la base de datos y la tabla (solo la primera vez; el comando es para Bash, por ejemplo Git Bash):

```bash
docker compose exec -T sqlserver bash -c 'exec /opt/mssql-tools18/bin/sqlcmd -S localhost -U sa -P "$MSSQL_SA_PASSWORD" -C' < db/schema.sql
```

4. Ejecuta las pruebas y la API:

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

La aplicación usa el usuario `sa` solo para desarrollo local. Pendiente:

- [x] Base de datos SQL con R2DBC
- [ ] Docker (para la aplicación) y Kubernetes
- [ ] Pipeline en Azure DevOps
- [ ] Despliegue en Azure