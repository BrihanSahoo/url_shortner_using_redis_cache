from pymongo import AsyncMongoClient
from  ..settings.config import settings

mongo = AsyncMongoClient(
    settings.MONGODB_URI
)

database = mongo[settings.DATABASE_NAME]

url_collection = database['url_collection']