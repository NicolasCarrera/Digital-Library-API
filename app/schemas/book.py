from pydantic import BaseModel, ConfigDict, Field

from app.models.book import Book


class BookRequest(BaseModel):
    model_config = ConfigDict(populate_by_name=True)

    titulo: str = Field(min_length=1)
    anio_publicacion: int | None = Field(default=None, alias="anioPublicacion")
    autor_id: int = Field(alias="autorId")
    usuario_prestado_id: int | None = Field(default=None, alias="usuarioPrestadoId")


class BorrowRequest(BaseModel):
    model_config = ConfigDict(populate_by_name=True)

    user_id: int = Field(alias="userId")


class BookResponse(BaseModel):
    model_config = ConfigDict(populate_by_name=True)

    id: int
    titulo: str
    anio_publicacion: int | None = Field(alias="anioPublicacion")
    autor_id: int = Field(alias="autorId")
    autor_nombre: str = Field(alias="autorNombre")
    usuario_prestado_id: int | None = Field(alias="usuarioPrestadoId")
    usuario_prestado_nombre: str | None = Field(alias="usuarioPrestadoNombre")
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
