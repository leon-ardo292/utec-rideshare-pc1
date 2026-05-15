# UTEC Rideshare / Spaces PC

Proyecto Spring Boot para la PC de reservas con arquitectura en 3 capas, DTOs, validaciones, manejo centralizado de excepciones y seguridad JWT.

## Snippets usados

El proyecto sigue los snippets de clase en:

- Bean Validation con mensajes personalizados en los DTOs.
- `ModelMapperConfig` con `modelMapper.getConfiguration().setAmbiguityIgnored(true)`.
- Mapeo entidad/DTO con `ModelMapper` en los services.
- Paginacion con `Pageable`, `@PageableDefault` y `PagedResponseDto<T>`.
- Seguridad stateless con `UserDetails`, `UserDetailsService`, `DaoAuthenticationProvider`, `JwtAuthorizationFilter` y `jjwt`.

## Requisitos cubiertos

- `POST /auth/register`: registra usuarios con email `@utec.edu.pe`, password minimo de 8 caracteres y username/email unicos.
- `POST /auth/login`: autentica y retorna un JWT con expiracion de 3600 segundos.
- `POST /spaces`: crea un espacio disponible.
- `GET /spaces`: lista espacios `AVAILABLE` con filtros `type`, `minCapacity`, `page` y `size`.
- `POST /bookings`: crea una reserva confirmada para el usuario autenticado.
- `GET /my-bookings`: lista solo las reservas del usuario autenticado.
- `POST /drivers`, `GET /drivers`: administra perfiles de conductores.
- `POST /vehicles`, `GET /vehicles`: administra vehiculos de conductores.
- `POST /coordinates`, `GET /coordinates`: administra puntos de origen/destino.
- `POST /rides`, `GET /rides`: administra viajes programados.
- `POST /reviews`, `GET /reviews`: administra reviews de viajes.

## Estructura

El paquete base es `com.utec.rideshare` y mantiene la organizacion por modulo:

- `user`
- `driver`
- `vehicle`
- `coordinate`
- `ride`
- `booking`
- `review`
- `exception`
- `security`

Los requisitos del PDF usan espacios de UTEC; por eso la entidad `Space` esta implementada dentro del modulo `vehicle`, manteniendo la estructura solicitada.

Ademas de `Space`, todos los modulos de rideshare tienen clases reales en sus cinco capas:

- `driver`: `Driver`, DTOs, repository, service y controller.
- `vehicle`: `Vehicle`, DTOs, repository, service y controller.
- `coordinate`: `Coordinate`, DTOs, repository, service y controller.
- `ride`: `Ride`, DTOs, repository, service y controller.
- `review`: `Review`, DTOs, repository, service y controller.

## Ejecutar

```bash
./mvnw spring-boot:run
```

En Windows:

```bash
mvnw.cmd spring-boot:run
```

## Flujo rapido

Registrar:

```http
POST /auth/register
Content-Type: application/json

{
  "username": "maria.lopez",
  "email": "maria.lopez@utec.edu.pe",
  "password": "Biblio2025"
}
```

Login:

```http
POST /auth/login
Content-Type: application/json

{
  "username": "maria.lopez",
  "password": "Biblio2025"
}
```

Crear espacio:

```http
POST /spaces
Authorization: Bearer <token>
Content-Type: application/json

{
  "name": "Lab H-201",
  "location": "Pabellon H, Piso 2",
  "capacity": 30,
  "type": "LAB"
}
```

Crear booking:

```http
POST /bookings
Authorization: Bearer <token>
Content-Type: application/json

{
  "spaceId": 1,
  "startTime": "2025-11-20T10:00:00-05:00",
  "endTime": "2025-11-20T12:00:00-05:00"
}
```

## Verificacion

```bash
mvnw.cmd test
```
