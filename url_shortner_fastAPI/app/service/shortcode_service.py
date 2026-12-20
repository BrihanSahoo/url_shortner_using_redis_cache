from ..service.redis_service import get_cache_url,set_cache_url
from ..database.mongo import url_collection
from ..utils.unique_shortcode import unique_shortcode_generation
from bson import ObjectId
from ..settings.config import settings
import json


async def covert_url_service(original_url:str,user_id:str):
    data1 = {
        'original_url' : original_url,
        'user_id' : user_id
    }
    result =await url_collection.insert_one(data1)
    id = str(result.inserted_id)
    short_code = unique_shortcode_generation(id+original_url)
    doc = await url_collection.find_one(
        {
            "_id" : id
        }
    )
    
    
    doc["short_code"] = short_code
    
    db_id = ObjectId(id)
    
    await url_collection.insert_one({
        "_id" : db_id,
        'short_code' : short_code,
        'original_url' : original_url,
        'user_id' : user_id
    })
    
    return {
        'short_code' : short_code,
        'base_url' : settings.BASE_URL
    }
    