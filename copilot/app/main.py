from pathlib import Path

from fastapi import FastAPI
from fastapi.responses import FileResponse
from fastapi.staticfiles import StaticFiles
from fastapi.middleware.cors import CORSMiddleware

from app.api.router import api_router
from app.core.config import settings

STATIC_DIR = Path(__file__).resolve().parent.parent / "static"


def create_app() -> FastAPI:
    """Create and configure the FastAPI application."""
    application = FastAPI(
        title=settings.app_name,
        description="A production-ready FastAPI project template.",
        version=settings.app_version,
        debug=settings.debug,
    )

    application.add_middleware(
        CORSMiddleware,
        allow_origins=settings.cors_origins,
        allow_credentials=True,
        allow_methods=["*"],
        allow_headers=["*"],
    )
    application.include_router(api_router)
    application.mount("/static", StaticFiles(directory=STATIC_DIR), name="static")

    @application.get("/", include_in_schema=False)
    async def root() -> FileResponse:
        """Serve the shopping storefront."""
        return FileResponse(STATIC_DIR / "index.html")

    @application.get("/products/{product_id}", include_in_schema=False)
    async def product_detail(product_id: int) -> FileResponse:
        """Serve the product detail page."""
        return FileResponse(STATIC_DIR / "product.html")

    @application.get("/compare", include_in_schema=False)
    async def compare_products() -> FileResponse:
        """Serve the product comparison page."""
        return FileResponse(STATIC_DIR / "compare.html")

    return application


app = create_app()
