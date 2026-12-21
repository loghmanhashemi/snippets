from pydantic import BaseModel, Field


class CartItemCreate(BaseModel):
    product_id: int = Field(gt=0)
    quantity: int = Field(gt=0)


class CartItemResponse(BaseModel):
    product_id: int
    name: str
    quantity: int
    unit_price: float
    subtotal: float


class CartResponse(BaseModel):
    items: list[CartItemResponse]
    total: float
