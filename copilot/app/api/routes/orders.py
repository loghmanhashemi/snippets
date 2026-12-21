from fastapi import APIRouter, HTTPException, status

from app.core.store import cart_items, store
from app.schemas.order import CheckoutRequest, OrderItemResponse, OrderResponse

router = APIRouter(prefix="/orders", tags=["orders"])


@router.post("/checkout", response_model=OrderResponse, status_code=status.HTTP_201_CREATED)
async def checkout(payload: CheckoutRequest) -> OrderResponse:
    """Create an order from the current cart."""
    if not store.cart:
        raise HTTPException(
            status_code=status.HTTP_400_BAD_REQUEST,
            detail="The cart is empty",
        )

    cart = cart_items()
    for item in cart:
        product = store.products[item.product_id]
        if item.quantity > product.stock:
            raise HTTPException(
                status_code=status.HTTP_400_BAD_REQUEST,
                detail=f"Only {product.stock} units of {product.name} are available",
            )

    order_items = [
        OrderItemResponse(
            product_id=item.product_id,
            name=item.name,
            quantity=item.quantity,
            unit_price=item.unit_price,
            subtotal=item.subtotal,
        )
        for item in cart
    ]
    order = OrderResponse(
        id=store.next_order_id,
        customer_name=payload.customer_name,
        email=payload.email,
        shipping_address=payload.shipping_address,
        status="confirmed",
        items=order_items,
        total=round(sum(item.subtotal for item in order_items), 2),
    )

    for item in order_items:
        product = store.products[item.product_id]
        store.products[item.product_id] = product.model_copy(
            update={"stock": product.stock - item.quantity}
        )

    store.orders[order.id] = order
    store.next_order_id += 1
    store.cart.clear()
    return order


@router.get("", response_model=list[OrderResponse])
async def list_orders() -> list[OrderResponse]:
    """List placed orders."""
    return list(store.orders.values())


@router.get("/{order_id}", response_model=OrderResponse)
async def get_order(order_id: int) -> OrderResponse:
    """Get an order by ID."""
    order = store.orders.get(order_id)
    if order is None:
        raise HTTPException(
            status_code=status.HTTP_404_NOT_FOUND,
            detail=f"Order {order_id} was not found",
        )
    return order
