from datetime import date, datetime
from typing import Any

from pydantic import BaseModel, ConfigDict, Field, field_serializer, field_validator


def parse_dd_mm_yyyy(value: Any) -> date | None:
    if value is None or isinstance(value, date):
        return value
    return datetime.strptime(value, "%d/%m/%Y").date()


class AuthorRequest(BaseModel):
    model_config = ConfigDict(
        json_schema_extra={"example": {"nombre": "Gabriel Garcia Marquez", "fechaNacimiento": "06/03/1927"}}
    )

    nombre: str = Field(min_length=1)
    fechaNacimiento: date | None = None

    @field_validator("fechaNacimiento", mode="before")
    @classmethod
    def validate_fecha_nacimiento(cls, value: Any) -> date | None:
        return parse_dd_mm_yyyy(value)


class AuthorResponse(BaseModel):
    model_config = ConfigDict(
        from_attributes=True,
        json_schema_extra={"example": {"id": 1, "nombre": "Gabriel Garcia Marquez", "fechaNacimiento": "06/03/1927"}},
    )

    id: int
    nombre: str
    fechaNacimiento: date | None = None

    @field_serializer("fechaNacimiento")
    def serialize_fecha_nacimiento(self, value: date | None) -> str | None:
        return value.strftime("%d/%m/%Y") if value else None
