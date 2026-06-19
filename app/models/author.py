from datetime import date
from typing import TYPE_CHECKING

from sqlalchemy import Date, String
from sqlalchemy.orm import Mapped, mapped_column, relationship

from app.db.session import Base

if TYPE_CHECKING:
    from app.models.book import Book


class Author(Base):
    __tablename__ = "authors"

    id: Mapped[int] = mapped_column(primary_key=True, autoincrement=True)
    nombre: Mapped[str] = mapped_column(String(255), nullable=False)
    fecha_nacimiento: Mapped[date | None] = mapped_column(Date)

    books: Mapped[list["Book"]] = relationship(back_populates="autor")

    @property
    def fechaNacimiento(self) -> date | None:
        return self.fecha_nacimiento
