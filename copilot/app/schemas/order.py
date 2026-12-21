from pydantic import BaseModel, Field


class CheckoutRequest(BaseModel):
    customer_name: str = Field(min_length=1, max_length=100)
    email: str = Field(pattern=r"^[^@\s]+@[^@\s]+\.[^@\s]+$")
    shipping_address: str = Field(min_length=1, max_length=500)


class OrderItemResponse(BaseModel):
    product_id: int
    name: str
    quantity: int
    unit_price: float
    subtotal: float


class OrderResponse(BaseModel):
    id: int
    customer_name: str
    email: str
    shipping_address: str
    status: str
    items: list[OrderItemResponse]
    total: float
