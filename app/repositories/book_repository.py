from sqlalchemy import select
from sqlalchemy.orm import Session, joinedload

from app.models.book import Book


def find_all(db: Session) -> list[Book]:
    statement = select(Book).options(joinedload(Book.autor), joinedload(Book.usuario_prestado)).order_by(Book.id)
    return list(db.scalars(statement).all())


def find_by_id(db: Session, book_id: int) -> Book | None:
    statement = select(Book).options(joinedload(Book.autor), joinedload(Book.usuario_prestado)).where(Book.id == book_id)
    return db.scalar(statement)


def save(db: Session, book: Book) -> Book:
    db.add(book)
    db.commit()
    db.refresh(book)
    return find_by_id(db, book.id) or book


def delete(db: Session, book: Book) -> None:
    db.delete(book)
    db.commit()
