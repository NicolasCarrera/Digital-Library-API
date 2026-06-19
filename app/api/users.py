from fastapi import APIRouter, Depends, status
from sqlalchemy.orm import Session

from app.api.dependencies import require_auth
from app.db.session import get_db
from app.schemas.user import UserRequest, UserResponse
from app.services import user_service

router = APIRouter(prefix="/users", tags=["Users"], dependencies=[Depends(require_auth)])


@router.get("", response_model=list[UserResponse])
def find_all(db: Session = Depends(get_db)) -> list[UserResponse]:
    return user_service.find_all(db)


@router.get("/{user_id}", response_model=UserResponse)
def find_by_id(user_id: int, db: Session = Depends(get_db)) -> UserResponse:
    return user_service.find_entity(db, user_id)


@router.post("", response_model=UserResponse, status_code=status.HTTP_201_CREATED)
def create(request: UserRequest, db: Session = Depends(get_db)) -> UserResponse:
    return user_service.create(db, request)


@router.put("/{user_id}", response_model=UserResponse)
def update(user_id: int, request: UserRequest, db: Session = Depends(get_db)) -> UserResponse:
    return user_service.update(db, user_id, request)


@router.delete("/{user_id}", status_code=status.HTTP_204_NO_CONTENT)
def delete(user_id: int, db: Session = Depends(get_db)) -> None:
    user_service.delete(db, user_id)
