from typing import TYPE_CHECKING

from sqlalchemy import ForeignKey, Integer, String
from sqlalchemy.orm import Mapped, mapped_column, relationship

from app.db.session import Base

if TYPE_CHECKING:
    from app.models.author import Author
    from app.models.user import User


class Book(Base):
    __tablename__ = "books"

    id: Mapped[int] = mapped_column(primary_key=True, autoincrement=True)
    titulo: Mapped[str] = mapped_column(String(255), nullable=False)
    anio_publicacion: Mapped[int | None] = mapped_column(Integer)
    autor_id: Mapped[int] = mapped_column(ForeignKey("authors.id"), nullable=False)
    usuario_prestado_id: Mapped[int | None] = mapped_column(ForeignKey("users.id"))

    autor: Mapped["Author"] = relationship(back_populates="books")
    usuario_prestado: Mapped["User | None"] = relationship(back_populates="books")
