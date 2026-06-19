from sqlalchemy.orm import Session

from app.core.errors import NotFoundError
from app.models.author import Author
from app.repositories import author_repository
from app.schemas.author import AuthorRequest


def find_all(db: Session) -> list[Author]:
    return author_repository.find_all(db)


def find_entity(db: Session, author_id: int) -> Author:
    author = author_repository.find_by_id(db, author_id)
    if not author:
        raise NotFoundError(f"Author not found with id {author_id}")
    return author


def create(db: Session, request: AuthorRequest) -> Author:
    author = Author(nombre=request.nombre, fecha_nacimiento=request.fecha_nacimiento)
    return author_repository.save(db, author)


def update(db: Session, author_id: int, request: AuthorRequest) -> Author:
    author = find_entity(db, author_id)
    author.nombre = request.nombre
    author.fecha_nacimiento = request.fecha_nacimiento
    return author_repository.save(db, author)


def delete(db: Session, author_id: int) -> None:
    author_repository.delete(db, find_entity(db, author_id))
