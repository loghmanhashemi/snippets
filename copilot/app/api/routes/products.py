from fastapi import APIRouter, HTTPException, status

from app.core.store import store
from app.schemas.product import ProductCreate, ProductResponse, ProductUpdate

router = APIRouter(prefix="/products", tags=["products"])


def _get_product(product_id: int) -> ProductResponse:
    product = store.products.get(product_id)
    if product is None:
        raise HTTPException(
            status_code=status.HTTP_404_NOT_FOUND,
            detail=f"Product {product_id} was not found",
        )
    return product


@router.get("", response_model=list[ProductResponse])
async def list_products() -> list[ProductResponse]:
    """List the shop catalog."""
    return list(store.products.values())


@router.post("", response_model=ProductResponse, status_code=status.HTTP_201_CREATED)
async def create_product(payload: ProductCreate) -> ProductResponse:
    """Add a product to the catalog."""
    product = ProductResponse(id=store.next_product_id, **payload.model_dump())
    store.products[product.id] = product
    store.next_product_id += 1
    return product


@router.get("/{product_id}", response_model=ProductResponse)
async def get_product(product_id: int) -> ProductResponse:
    """Get a product by ID."""
    return _get_product(product_id)


@router.patch("/{product_id}", response_model=ProductResponse)
async def update_product(product_id: int, payload: ProductUpdate) -> ProductResponse:
    """Update a product."""
    product = _get_product(product_id)
    updated = product.model_copy(update=payload.model_dump(exclude_unset=True))
    store.products[product_id] = updated
    return updated


@router.delete("/{product_id}", status_code=status.HTTP_204_NO_CONTENT)
async def delete_product(product_id: int) -> None:
    """Remove a product from the catalog."""
    _get_product(product_id)
    del store.products[product_id]
    store.cart.pop(product_id, None)
