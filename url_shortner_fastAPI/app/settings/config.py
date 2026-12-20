from pydantic_settings import BaseSettings,SettingsConfigDict
import os
from dotenv import load_dotenv

load_dotenv()


class Settings(BaseSettings):
    REDIS_URL : str
    MONGODB_URI : str
    DATABASE_NAME : str
    CACHE_EXPIRY : int
    BASE_URL : str
    
    model_config = SettingsConfigDict(
        env_file=".env",
        env_file_encoding="utf-8",
        case_sensitive=True
    )


settings = Settings()