from unittest.mock import Mock

import pytest

from app.core.errors import ConflictError
from app.models.author import Author
from app.models.book import Book
from app.models.user import User
from app.services import book_service


def test_borrow_uses_services_and_assigns_user(monkeypatch):
    db = Mock()
    user = User(id=2, nombre="Ana", email="ana@example.com")
    author = Author(id=1, nombre="Author")
    book = Book(id=10, titulo="Book", anio_publicacion=2024, autor=author)
    saved = Book(id=10, titulo="Book", anio_publicacion=2024, autor=author, usuario_prestado=user)

    monkeypatch.setattr(book_service, "find_entity", Mock(return_value=book))
    monkeypatch.setattr(book_service.user_service, "find_entity", Mock(return_value=user))
    monkeypatch.setattr(book_service.book_repository, "save", Mock(return_value=saved))

    response = book_service.borrow(db, 10, 2)

    assert response.usuarioPrestadoId == 2
    assert response.disponible is False
    book_service.user_service.find_entity.assert_called_once_with(db, 2)


def test_borrow_rejects_borrowed_book(monkeypatch):
    db = Mock()
    book = Book(id=10, titulo="Book", usuario_prestado_id=2)
    monkeypatch.setattr(book_service, "find_entity", Mock(return_value=book))

    with pytest.raises(ConflictError):
        book_service.borrow(db, 10, 3)
