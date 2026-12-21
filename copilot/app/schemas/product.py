from pydantic import BaseModel, ConfigDict, Field


class ProductCreate(BaseModel):
    name: str = Field(min_length=1, max_length=100)
    description: str | None = Field(default=None, max_length=500)
    price: float = Field(gt=0)
    stock: int = Field(ge=0)
    long_description: str = Field(default="", max_length=1500)
    specifications: dict[str, str] = Field(default_factory=dict)


class ProductUpdate(BaseModel):
    name: str | None = Field(default=None, min_length=1, max_length=100)
    description: str | None = Field(default=None, max_length=500)
    price: float | None = Field(default=None, gt=0)
    stock: int | None = Field(default=None, ge=0)
    long_description: str | None = Field(default=None, max_length=1500)
    specifications: dict[str, str] | None = None


class ProductResponse(ProductCreate):
    id: int

    model_config = ConfigDict(from_attributes=True)
