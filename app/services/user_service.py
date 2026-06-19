from sqlalchemy.exc import IntegrityError
from sqlalchemy.orm import Session

from app.core.errors import ConflictError, NotFoundError
from app.models.user import User
from app.repositories import user_repository
from app.schemas.user import UserRequest


def find_all(db: Session) -> list[User]:
    return user_repository.find_all(db)


def find_entity(db: Session, user_id: int) -> User:
    user = user_repository.find_by_id(db, user_id)
    if not user:
        raise NotFoundError(f"User not found with id {user_id}")
    return user


def create(db: Session, request: UserRequest) -> User:
    if user_repository.find_by_email(db, str(request.email)):
        raise ConflictError(f"User email already exists: {request.email}")
    return user_repository.save(db, User(nombre=request.nombre, email=str(request.email)))


def update(db: Session, user_id: int, request: UserRequest) -> User:
    user = find_entity(db, user_id)
    existing = user_repository.find_by_email(db, str(request.email))
    if existing and existing.id != user_id:
        raise ConflictError(f"User email already exists: {request.email}")
    user.nombre = request.nombre
    user.email = str(request.email)
    try:
        return user_repository.save(db, user)
    except IntegrityError as exc:
        raise ConflictError("User conflicts with existing data") from exc


def delete(db: Session, user_id: int) -> None:
    user_repository.delete(db, find_entity(db, user_id))
