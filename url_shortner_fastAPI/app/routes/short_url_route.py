from ..service.redis_service import get_cache_url,set_cache_url
from ..service.shortcode_service import covert_url_service
from ..service.redirect_service import redirect_url
from fastapi import APIRouter,HTTPException


url_router = APIRouter(
    prefix="/api/v1"
)


@url_router.get("/")
async def get_short_url(original_url:str,user_id:str):
    data = await covert_url_service(original_url,user_id)
    short_code = data['short_code']
    base_url = data['base_url']
    await set_cache_url(original_url,short_code)
    return base_url+short_code


@url_router.post("/{short_code}")
async def redirect_url(short_code:str):
    return await redirect_url(short_code)