# Digital Library API

API REST para una biblioteca digital. Permite gestionar usuarios, autores y libros, buscar libros, registrar prestamos y devolver libros.

## Aspectos Tecnicos

- Java 21 con Spring Boot 3.5.15.
- PostgreSQL con JPA/Hibernate y migraciones Flyway.
- Seguridad con JWT Bearer.
- Documentacion con Swagger/OpenAPI.
- Tests con JUnit, Mockito, MockMvc, Testcontainers y cobertura JaCoCo.
- Ejecucion local recomendada con Docker Compose.

## Configuracion

El proyecto incluye `.env.example` con valores listos para pruebas locales.

Copia el archivo:

```bash
cp .env.example .env
```

Si necesitas cambiar credenciales, edita `.env` antes de levantar el proyecto.

## Ejecutar Localmente

Compila la aplicacion:

```bash
./mvnw -DskipTests package
```

Levanta PostgreSQL y la API:

```bash
docker compose up -d --build
```

Verifica que la API este activa:

```bash
curl http://localhost:8080/api/v1/actuator/health
```

La API queda disponible en:

```text
http://localhost:8080/api/v1
```

Para detener los servicios:

```bash
docker compose down
```

## Documentacion

Swagger UI:

```text
http://localhost:8080/api/v1/swagger-ui/index.html
```

OpenAPI JSON:

```text
http://localhost:8080/api/v1/v3/api-docs
```

La documentacion incluye ejemplos de entrada y salida.

## Autenticacion

Primero genera un token:

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin"}'
```

Usa el token en endpoints protegidos:

```bash
curl http://localhost:8080/api/v1/books \
  -H "Authorization: Bearer <TOKEN>"
```

## Endpoints Principales

Usuarios:

- `GET /api/v1/users`
- `GET /api/v1/users/{id}`
- `POST /api/v1/users`
- `PUT /api/v1/users/{id}`
- `DELETE /api/v1/users/{id}`

Autores:

- `GET /api/v1/authors`
- `GET /api/v1/authors/{id}`
- `POST /api/v1/authors`
- `PUT /api/v1/authors/{id}`
- `DELETE /api/v1/authors/{id}`

Libros:

- `GET /api/v1/books`
- `GET /api/v1/books/{id}`
- `POST /api/v1/books`
- `PUT /api/v1/books/{id}`
- `DELETE /api/v1/books/{id}`
- `GET /api/v1/books/search?title=&author=&year=`
- `POST /api/v1/books/{bookId}/borrow`
- `POST /api/v1/books/{bookId}/return`

## Ejemplos Rapidos

Crear usuario:

```bash
curl -X POST http://localhost:8080/api/v1/users \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Ana Gomez","email":"ana.gomez@example.com"}'
```

Crear autor:

```bash
curl -X POST http://localhost:8080/api/v1/authors \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Gabriel Garcia Marquez","fechaNacimiento":"06/03/1927"}'
```

Crear libro:

```bash
curl -X POST http://localhost:8080/api/v1/books \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Cien anos de soledad","anioPublicacion":1967,"autorId":1}'
```

Buscar libros:

```bash
curl "http://localhost:8080/api/v1/books/search?title=Cien&author=Gabriel&year=1967" \
  -H "Authorization: Bearer <TOKEN>"
```

Registrar prestamo:

```bash
curl -X POST http://localhost:8080/api/v1/books/1/borrow \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"userId":1}'
```

Devolver libro:

```bash
curl -X POST http://localhost:8080/api/v1/books/1/return \
  -H "Authorization: Bearer <TOKEN>"
```

## Tests Y Cobertura

Ejecutar tests:

```bash
./mvnw test
```

Ejecutar tests y generar el reporte de cobertura con JaCoCo:

```bash
./mvnw verify
```
