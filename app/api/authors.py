from fastapi import APIRouter, Depends, status
from sqlalchemy.orm import Session

from app.api.dependencies import require_auth
from app.db.session import get_db
from app.schemas.author import AuthorRequest, AuthorResponse
from app.services import author_service

router = APIRouter(prefix="/authors", tags=["Authors"], dependencies=[Depends(require_auth)])


@router.get("", response_model=list[AuthorResponse])
def find_all(db: Session = Depends(get_db)) -> list[AuthorResponse]:
    return author_service.find_all(db)


@router.get("/{author_id}", response_model=AuthorResponse)
def find_by_id(author_id: int, db: Session = Depends(get_db)) -> AuthorResponse:
    return author_service.find_entity(db, author_id)


@router.post("", response_model=AuthorResponse, status_code=status.HTTP_201_CREATED)
def create(request: AuthorRequest, db: Session = Depends(get_db)) -> AuthorResponse:
    return author_service.create(db, request)


@router.put("/{author_id}", response_model=AuthorResponse)
def update(author_id: int, request: AuthorRequest, db: Session = Depends(get_db)) -> AuthorResponse:
    return author_service.update(db, author_id, request)


@router.delete("/{author_id}", status_code=status.HTTP_204_NO_CONTENT)
def delete(author_id: int, db: Session = Depends(get_db)) -> None:
    author_service.delete(db, author_id)
