from sqlalchemy import select
from sqlalchemy.orm import Session

from app.models.user import User


def find_all(db: Session) -> list[User]:
    return list(db.scalars(select(User).order_by(User.id)).all())


def find_by_id(db: Session, user_id: int) -> User | None:
    return db.get(User, user_id)


def find_by_email(db: Session, email: str) -> User | None:
    return db.scalar(select(User).where(User.email == email))


def save(db: Session, user: User) -> User:
    db.add(user)
    db.commit()
    db.refresh(user)
    return user


def delete(db: Session, user: User) -> None:
    db.delete(user)
    db.commit()
