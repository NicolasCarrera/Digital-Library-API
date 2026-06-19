# Digital Library API - FastAPI

API REST para biblioteca digital. Gestiona usuarios, autores, libros, busqueda, prestamos y devoluciones.

## Tecnico

- Python 3.12 + FastAPI.
- PostgreSQL con SQLAlchemy ORM.
- JWT Bearer simple.
- Swagger automatico en FastAPI.
- Tests con pytest, mocks y cobertura minima 80%.

## Configuracion

Copiar variables locales:

```bash
cp .env.example .env
```

Crear entorno e instalar dependencias:

```bash
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
```

Levantar PostgreSQL local:

```bash
docker compose up -d
```

Ejecutar API:

```bash
uvicorn app.main:app --reload
```

API:

```text
http://localhost:8000/api/v1
```

Swagger:

```text
http://localhost:8000/api/v1/docs
```

## Autenticacion

```bash
curl -X POST http://localhost:8000/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin"}'
```

Usar token por curl:

```bash
curl http://localhost:8000/api/v1/books \
  -H "Authorization: Bearer <TOKEN>"
```

En Swagger, primero ejecuta `/api/v1/auth/login`, copia `token`, presiona `Authorize` y pega solo el token. Swagger agregara `Bearer` al header.

## Endpoints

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

## Tests Y Cobertura

```bash
pytest
```

La cobertura minima configurada es 80%.
