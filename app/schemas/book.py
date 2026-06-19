from pydantic import BaseModel, ConfigDict, Field

from app.models.book import Book


class BookRequest(BaseModel):
    model_config = ConfigDict(
        json_schema_extra={
            "example": {"titulo": "Cien anos de soledad", "anioPublicacion": 1967, "autorId": 1}
        }
    )

    titulo: str = Field(min_length=1)
    anioPublicacion: int | None = None
    autorId: int
    usuarioPrestadoId: int | None = None


class BorrowRequest(BaseModel):
    model_config = ConfigDict(json_schema_extra={"example": {"userId": 1}})

    userId: int


class BookResponse(BaseModel):
    model_config = ConfigDict(
        json_schema_extra={
            "example": {
                "id": 1,
                "titulo": "Cien anos de soledad",
                "anioPublicacion": 1967,
                "autorId": 1,
                "autorNombre": "Gabriel Garcia Marquez",
                "usuarioPrestadoId": None,
                "usuarioPrestadoNombre": None,
                "disponible": True,
            }
        }
    )

    id: int
    titulo: str
    anioPublicacion: int | None
    autorId: int
    autorNombre: str
    usuarioPrestadoId: int | None
    usuarioPrestadoNombre: str | None
    disponible: bool

    @classmethod
    def from_model(cls, book: Book) -> "BookResponse":
        usuario_prestado_id = book.usuario_prestado_id or (book.usuario_prestado.id if book.usuario_prestado else None)
        return cls(
            id=book.id,
            titulo=book.titulo,
            anioPublicacion=book.anio_publicacion,
            autorId=book.autor_id or book.autor.id,
            autorNombre=book.autor.nombre,
            usuarioPrestadoId=usuario_prestado_id,
            usuarioPrestadoNombre=book.usuario_prestado.nombre if book.usuario_prestado else None,
            disponible=usuario_prestado_id is None,
        )
