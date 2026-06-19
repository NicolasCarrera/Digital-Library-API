from datetime import datetime
from contextlib import asynccontextmanager
from collections.abc import AsyncIterator

from fastapi import FastAPI, Request, status
from fastapi.exceptions import RequestValidationError
from fastapi.responses import JSONResponse
from sqlalchemy.exc import IntegrityError

from app import models
from app.api import api_router
from app.core.errors import ConflictError, NotFoundError
from app.db.session import Base, engine


@asynccontextmanager
async def lifespan(app: FastAPI) -> AsyncIterator[None]:
    Base.metadata.create_all(bind=engine)
    yield


app = FastAPI(
    title="Digital Library API",
    docs_url="/api/v1/docs",
    openapi_url="/api/v1/openapi.json",
    lifespan=lifespan,
)
app.include_router(api_router)


@app.get("/api/v1/actuator/health", tags=["Health"])
def health() -> dict[str, str]:
    return {"status": "UP"}


@app.exception_handler(NotFoundError)
def handle_not_found(request: Request, exc: NotFoundError) -> JSONResponse:
    return error_response(request, status.HTTP_404_NOT_FOUND, "Not Found", str(exc))


@app.exception_handler(ConflictError)
def handle_conflict(request: Request, exc: ConflictError) -> JSONResponse:
    return error_response(request, status.HTTP_409_CONFLICT, "Conflict", str(exc))


@app.exception_handler(RequestValidationError)
def handle_validation(request: Request, exc: RequestValidationError) -> JSONResponse:
    return error_response(request, status.HTTP_400_BAD_REQUEST, "Bad Request", str(exc.errors()))


@app.exception_handler(IntegrityError)
def handle_integrity(request: Request, exc: IntegrityError) -> JSONResponse:
    return error_response(request, status.HTTP_409_CONFLICT, "Conflict", "Request conflicts with existing data")


def error_response(request: Request, status_code: int, error: str, message: str) -> JSONResponse:
    return JSONResponse(
        status_code=status_code,
        content={
            "timestamp": datetime.now().isoformat(),
            "status": status_code,
            "error": error,
            "message": message,
            "path": request.url.path,
        },
    )
