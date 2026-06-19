from app.schemas.auth import LoginRequest, LoginResponse
from app.schemas.author import AuthorRequest, AuthorResponse
from app.schemas.book import BookRequest, BookResponse, BorrowRequest
from app.schemas.user import UserRequest, UserResponse

__all__ = [
    "AuthorRequest",
    "AuthorResponse",
    "BookRequest",
    "BookResponse",
    "BorrowRequest",
    "LoginRequest",
    "LoginResponse",
    "UserRequest",
    "UserResponse",
]
