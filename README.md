# Digital Library API - FastAPI

Base vacia para recrear API de biblioteca digital en Python con FastAPI.

## Configuracion

Python requerido: `3.12+`.

Crear entorno virtual:

```bash
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
```

Variables locales:

```bash
cp .env.example .env
```

## Ejecutar

```bash
uvicorn app.main:app --reload
```

Swagger UI:

```text
http://localhost:8000/docs
```

## Estructura

```text
app/
  api/           rutas FastAPI
  core/          configuracion y seguridad
  db/            conexion DB y migraciones
  models/        modelos ORM
  repositories/  acceso a datos
  schemas/       DTOs/Pydantic
  services/      reglas de negocio
tests/           pruebas
```

## Plan

1. Reusar schema PostgreSQL de version Spring Boot: `users`, `authors`, `books`.
2. Crear modelos SQLAlchemy equivalentes.
3. Crear schemas Pydantic con fechas `dd/MM/yyyy`.
4. Implementar CRUD usuarios/autores/libros.
5. Implementar busqueda, prestamo y devolucion.
6. Implementar JWT simple.
7. Agregar tests con mocks y cobertura minima 80%.
