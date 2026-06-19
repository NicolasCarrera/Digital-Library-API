from datetime import date, datetime
from typing import Any

from pydantic import BaseModel, ConfigDict, Field, field_serializer, field_validator


def parse_dd_mm_yyyy(value: Any) -> date | None:
    if value is None or isinstance(value, date):
        return value
    return datetime.strptime(value, "%d/%m/%Y").date()


class AuthorRequest(BaseModel):
    model_config = ConfigDict(populate_by_name=True)

    nombre: str = Field(min_length=1)
    fecha_nacimiento: date | None = Field(default=None, alias="fechaNacimiento")

    @field_validator("fecha_nacimiento", mode="before")
    @classmethod
    def validate_fecha_nacimiento(cls, value: Any) -> date | None:
        return parse_dd_mm_yyyy(value)


class AuthorResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)

    id: int
    nombre: str
    fecha_nacimiento: date | None = Field(default=None, alias="fechaNacimiento")

    @field_serializer("fecha_nacimiento")
    def serialize_fecha_nacimiento(self, value: date | None) -> str | None:
        return value.strftime("%d/%m/%Y") if value else None
