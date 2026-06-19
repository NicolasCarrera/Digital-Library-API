from datetime import datetime

from pydantic import BaseModel, ConfigDict, EmailStr, Field


class UserRequest(BaseModel):
    model_config = ConfigDict(populate_by_name=True)

    nombre: str = Field(min_length=1)
    email: EmailStr


class UserResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)

    id: int
    nombre: str
    email: EmailStr
    fecha_registro: datetime = Field(alias="fechaRegistro")
