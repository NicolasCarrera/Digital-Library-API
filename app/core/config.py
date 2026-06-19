from functools import lru_cache

from pydantic_settings import BaseSettings, SettingsConfigDict


class Settings(BaseSettings):
    model_config = SettingsConfigDict(env_file=".env", extra="ignore")

    database_url: str = "postgresql+psycopg://library_user:library_password@localhost:5432/library_db"
    auth_username: str = "admin"
    auth_password: str = "admin"
    jwt_secret: str = "esta-es-una-clave-local-de-desarrollo-con-suficiente-longitud"
    jwt_expiration_minutes: int = 60


@lru_cache
def get_settings() -> Settings:
    return Settings()
