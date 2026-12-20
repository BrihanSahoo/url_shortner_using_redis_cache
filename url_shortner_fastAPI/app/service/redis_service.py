from ..database.redis import redis_client
from ..settings.config import settings

async def set_cache_url(original_url:str,short_code:str):
    
    key = f"url:{short_code}"
    
    await redis_client.set(key,original_url,ex=settings.CACHE_EXPIRY)
    

async def get_cache_url(short_code:str):
    key = f"url:{short_code}"
    cached_url = await redis_client.get(key)
    return cached_url