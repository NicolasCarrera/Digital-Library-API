from datetime import datetime

from pydantic import BaseModel, ConfigDict, EmailStr, Field


class UserRequest(BaseModel):
    model_config = ConfigDict(
        populate_by_name=True,
        json_schema_extra={"example": {"nombre": "Ana Gomez", "email": "ana.gomez@example.com"}},
    )

    nombre: str = Field(min_length=1)
    email: EmailStr


class UserResponse(BaseModel):
    model_config = ConfigDict(
        from_attributes=True,
        json_schema_extra={
            "example": {
                "id": 1,
                "nombre": "Ana Gomez",
                "email": "ana.gomez@example.com",
                "fechaRegistro": "2026-06-19T10:30:00",
            }
        },
    )

    id: int
    nombre: str
    email: EmailStr
    fechaRegistro: datetime
