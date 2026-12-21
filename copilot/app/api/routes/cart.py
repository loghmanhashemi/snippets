from fastapi import APIRouter, HTTPException, status

from app.core.store import cart_items, store
from app.schemas.cart import CartItemCreate, CartResponse

router = APIRouter(prefix="/cart", tags=["cart"])


@router.get("", response_model=CartResponse)
async def get_cart() -> CartResponse:
    """Return the current cart and its total."""
    items = cart_items()
    return CartResponse(
        items=items,
        total=round(sum(item.subtotal for item in items), 2),
    )


@router.post("/items", response_model=CartResponse)
async def add_to_cart(payload: CartItemCreate) -> CartResponse:
    """Add a product to the cart."""
    product = store.products.get(payload.product_id)
    if product is None:
        raise HTTPException(
            status_code=status.HTTP_404_NOT_FOUND,
            detail=f"Product {payload.product_id} was not found",
        )

    quantity = store.cart.get(payload.product_id, 0) + payload.quantity
    if quantity > product.stock:
        raise HTTPException(
            status_code=status.HTTP_400_BAD_REQUEST,
            detail=f"Only {product.stock} units of {product.name} are available",
        )

    store.cart[payload.product_id] = quantity
    return await get_cart()


@router.delete("/items/{product_id}", status_code=status.HTTP_204_NO_CONTENT)
async def remove_from_cart(product_id: int) -> None:
    """Remove a product from the cart."""
    if product_id not in store.cart:
        raise HTTPException(
            status_code=status.HTTP_404_NOT_FOUND,
            detail=f"Product {product_id} is not in the cart",
        )
    del store.cart[product_id]
