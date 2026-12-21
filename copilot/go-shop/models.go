package main

type Product struct {
	ID              int               `json:"id"`
	Name            string            `json:"name" binding:"required,min=1,max=100"`
	Description     string            `json:"description" binding:"max=500"`
	LongDescription string            `json:"long_description" binding:"max=1500"`
	Price           float64           `json:"price" binding:"required,gt=0"`
	Stock           int               `json:"stock" binding:"required,gte=0"`
	Specifications  map[string]string `json:"specifications"`
}

type ProductUpdate struct {
	Name            *string            `json:"name" binding:"omitempty,min=1,max=100"`
	Description     *string            `json:"description" binding:"omitempty,max=500"`
	LongDescription *string            `json:"long_description" binding:"omitempty,max=1500"`
	Price           *float64           `json:"price" binding:"omitempty,gt=0"`
	Stock           *int               `json:"stock" binding:"omitempty,gte=0"`
	Specifications  *map[string]string `json:"specifications"`
}

type CartItemCreate struct {
	ProductID int `json:"product_id" binding:"required,gt=0"`
	Quantity  int `json:"quantity" binding:"required,gt=0"`
}

type CartItemResponse struct {
	ProductID int     `json:"product_id"`
	Name      string  `json:"name"`
	Quantity  int     `json:"quantity"`
	UnitPrice float64 `json:"unit_price"`
	Subtotal  float64 `json:"subtotal"`
}

type CartResponse struct {
	Items []CartItemResponse `json:"items"`
	Total float64            `json:"total"`
}

type CheckoutRequest struct {
	CustomerName    string `json:"customer_name" binding:"required,min=1,max=100"`
	Email           string `json:"email" binding:"required,email"`
	ShippingAddress string `json:"shipping_address" binding:"required,min=1,max=500"`
}

type OrderItemResponse struct {
	ProductID int     `json:"product_id"`
	Name      string  `json:"name"`
	Quantity  int     `json:"quantity"`
	UnitPrice float64 `json:"unit_price"`
	Subtotal  float64 `json:"subtotal"`
}

type OrderResponse struct {
	ID              int                 `json:"id"`
	CustomerName    string              `json:"customer_name"`
	Email           string              `json:"email"`
	ShippingAddress string              `json:"shipping_address"`
	Status          string              `json:"status"`
	Items           []OrderItemResponse `json:"items"`
	Total           float64             `json:"total"`
}
