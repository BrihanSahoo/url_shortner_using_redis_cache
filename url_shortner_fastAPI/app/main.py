from fastapi import FastAPI
from .routes.short_url_route import url_router

app = FastAPI()


app.include_router(url_router)

@app.get("/health")
async def health():
    return {
        "status" : "Good !!!"
    }