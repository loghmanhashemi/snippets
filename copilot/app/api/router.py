from fastapi import APIRouter

from app.api.routes import cart, health, orders, products

api_router = APIRouter()
api_router.include_router(health.router)
api_router.include_router(products.router, prefix="/api/v1")
api_router.include_router(cart.router, prefix="/api/v1")
api_router.include_router(orders.router, prefix="/api/v1")
