from ..service.redis_service import get_cache_url,set_cache_url
from ..database.mongo import url_collection
import json

async def redirect_url(short_code:str):
    original_url = await get_cache_url(short_code)
    if original_url is not None:
        return original_url
        
    doc = await url_collection.find_one({
        "short_code" : short_code
    })
    
    doc = json.dumps(doc,indent=4, default=str)
    
    original_url = doc['original_url']
    await set_cache_url(original_url,short_code)
    return original_url