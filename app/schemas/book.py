from pydantic import BaseModel, Field

from app.models.book import Book


class BookRequest(BaseModel):
    titulo: str = Field(min_length=1)
    anio_publicacion: int | None = None
    autor_id: int
    usuario_prestado_id: int | None = None


class BorrowRequest(BaseModel):
    user_id: int


class BookResponse(BaseModel):
    id: int
    titulo: str
    anio_publicacion: int | None
    autor_id: int
    autor_nombre: str
    usuario_prestado_id: int | None
    usuario_prestado_nombre: str | None
    disponible: bool

    @classmethod
    def from_model(cls, book: Book) -> "BookResponse":
        return cls(
            id=book.id,
            titulo=book.titulo,
            anio_publicacion=book.anio_publicacion,
            autor_id=book.autor_id,
            autor_nombre=book.autor.nombre,
            usuario_prestado_id=book.usuario_prestado_id,
            usuario_prestado_nombre=book.usuario_prestado.nombre if book.usuario_prestado else None,
            disponible=book.usuario_prestado_id is None,
        )
