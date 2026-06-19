from sqlalchemy import select
from sqlalchemy.orm import Session

from app.models.author import Author


def find_all(db: Session) -> list[Author]:
    return list(db.scalars(select(Author).order_by(Author.id)).all())


def find_by_id(db: Session, author_id: int) -> Author | None:
    return db.get(Author, author_id)


def save(db: Session, author: Author) -> Author:
    db.add(author)
    db.commit()
    db.refresh(author)
    return author


def delete(db: Session, author: Author) -> None:
    db.delete(author)
    db.commit()
