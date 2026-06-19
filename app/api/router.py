from fastapi import APIRouter

from app.api import auth, authors, books, users

api_router = APIRouter(prefix="/api/v1")
api_router.include_router(auth.router)
api_router.include_router(users.router)
api_router.include_router(authors.router)
api_router.include_router(books.router)
