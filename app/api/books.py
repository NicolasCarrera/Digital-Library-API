from fastapi import APIRouter, Depends, status
from sqlalchemy.orm import Session

from app.api.dependencies import require_auth
from app.db.session import get_db
from app.schemas.book import BookRequest, BookResponse, BorrowRequest
from app.services import book_service

router = APIRouter(prefix="/books", tags=["Books"], dependencies=[Depends(require_auth)])


@router.get("", response_model=list[BookResponse])
def find_all(db: Session = Depends(get_db)) -> list[BookResponse]:
    return book_service.find_all(db)


@router.get("/search", response_model=list[BookResponse])
def search(
    title: str | None = None,
    author: str | None = None,
    year: int | None = None,
    db: Session = Depends(get_db),
) -> list[BookResponse]:
    return book_service.search(db, title, author, year)


@router.get("/{book_id}", response_model=BookResponse)
def find_by_id(book_id: int, db: Session = Depends(get_db)) -> BookResponse:
    return book_service.find_by_id(db, book_id)


@router.post("", response_model=BookResponse, status_code=status.HTTP_201_CREATED)
def create(request: BookRequest, db: Session = Depends(get_db)) -> BookResponse:
    return book_service.create(db, request)


@router.put("/{book_id}", response_model=BookResponse)
def update(book_id: int, request: BookRequest, db: Session = Depends(get_db)) -> BookResponse:
    return book_service.update(db, book_id, request)


@router.delete("/{book_id}", status_code=status.HTTP_204_NO_CONTENT)
def delete(book_id: int, db: Session = Depends(get_db)) -> None:
    book_service.delete(db, book_id)


@router.post("/{book_id}/borrow", response_model=BookResponse)
def borrow(book_id: int, request: BorrowRequest, db: Session = Depends(get_db)) -> BookResponse:
    return book_service.borrow(db, book_id, request.user_id)


@router.post("/{book_id}/return", response_model=BookResponse)
def return_book(book_id: int, db: Session = Depends(get_db)) -> BookResponse:
    return book_service.return_book(db, book_id)
