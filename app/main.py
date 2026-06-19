from fastapi import FastAPI

from app import models
from app.db.session import Base, engine

app = FastAPI(title="Digital Library API")


@app.on_event("startup")
def create_tables() -> None:
    Base.metadata.create_all(bind=engine)
