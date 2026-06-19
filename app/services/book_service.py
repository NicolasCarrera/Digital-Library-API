from sqlalchemy import select
from sqlalchemy.orm import Session, joinedload

from app.core.errors import ConflictError, NotFoundError
from app.models.author import Author
from app.models.book import Book
from app.repositories import book_repository
from app.schemas.book import BookRequest, BookResponse
from app.services import author_service, user_service


def find_all(db: Session) -> list[BookResponse]:
    return [BookResponse.from_model(book) for book in book_repository.find_all(db)]


def find_entity(db: Session, book_id: int) -> Book:
    book = book_repository.find_by_id(db, book_id)
    if not book:
        raise NotFoundError(f"Book not found with id {book_id}")
    return book


def find_by_id(db: Session, book_id: int) -> BookResponse:
    return BookResponse.from_model(find_entity(db, book_id))


def search(db: Session, title: str | None, author: str | None, year: int | None) -> list[BookResponse]:
    statement = select(Book).options(joinedload(Book.autor), joinedload(Book.usuario_prestado)).join(Author)
    if title:
        statement = statement.where(Book.titulo.ilike(f"%{title}%"))
    if author:
        statement = statement.where(Author.nombre.ilike(f"%{author}%"))
    if year is not None:
        statement = statement.where(Book.anio_publicacion == year)
    return [BookResponse.from_model(book) for book in db.scalars(statement.order_by(Book.id)).all()]


def create(db: Session, request: BookRequest) -> BookResponse:
    author = author_service.find_entity(db, request.autor_id)
    user = user_service.find_entity(db, request.usuario_prestado_id) if request.usuario_prestado_id else None
    book = Book(
        titulo=request.titulo,
        anio_publicacion=request.anio_publicacion,
        autor=author,
        usuario_prestado=user,
    )
    return BookResponse.from_model(book_repository.save(db, book))


def update(db: Session, book_id: int, request: BookRequest) -> BookResponse:
    book = find_entity(db, book_id)
    book.titulo = request.titulo
    book.anio_publicacion = request.anio_publicacion
    book.autor = author_service.find_entity(db, request.autor_id)
    book.usuario_prestado = user_service.find_entity(db, request.usuario_prestado_id) if request.usuario_prestado_id else None
    return BookResponse.from_model(book_repository.save(db, book))


def delete(db: Session, book_id: int) -> None:
    book_repository.delete(db, find_entity(db, book_id))


def borrow(db: Session, book_id: int, user_id: int) -> BookResponse:
    book = find_entity(db, book_id)
    if book.usuario_prestado_id is not None:
        raise ConflictError(f"Book already borrowed with id {book_id}")
    book.usuario_prestado = user_service.find_entity(db, user_id)
    return BookResponse.from_model(book_repository.save(db, book))


def return_book(db: Session, book_id: int) -> BookResponse:
    book = find_entity(db, book_id)
    if book.usuario_prestado_id is None:
        raise ConflictError(f"Book is not borrowed with id {book_id}")
    book.usuario_prestado = None
    return BookResponse.from_model(book_repository.save(db, book))
