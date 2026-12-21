package main

import (
	"net/http"
	"strconv"

	"github.com/gin-gonic/gin"
)

func listProducts(c *gin.Context) {
	shop.mu.RLock()
	defer shop.mu.RUnlock()
	products := make([]Product, 0, len(shop.products))
	for id := 1; id < shop.nextProductID; id++ {
		if product, ok := shop.products[id]; ok {
			products = append(products, product)
		}
	}
	c.JSON(http.StatusOK, products)
}

func createProduct(c *gin.Context) {
	var payload Product
	if err := c.ShouldBindJSON(&payload); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"detail": err.Error()})
		return
	}
	shop.mu.Lock()
	defer shop.mu.Unlock()
	payload.ID = shop.nextProductID
	shop.nextProductID++
	shop.products[payload.ID] = payload
	c.JSON(http.StatusCreated, payload)
}

func getProduct(c *gin.Context) {
	id, ok := productID(c)
	if !ok {
		return
	}
	shop.mu.RLock()
	product, exists := shop.products[id]
	shop.mu.RUnlock()
	if !exists {
		c.JSON(http.StatusNotFound, gin.H{"detail": "Product not found"})
		return
	}
	c.JSON(http.StatusOK, product)
}

func updateProduct(c *gin.Context) {
	id, ok := productID(c)
	if !ok {
		return
	}
	var payload ProductUpdate
	if err := c.ShouldBindJSON(&payload); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"detail": err.Error()})
		return
	}
	shop.mu.Lock()
	defer shop.mu.Unlock()
	product, exists := shop.products[id]
	if !exists {
		c.JSON(http.StatusNotFound, gin.H{"detail": "Product not found"})
		return
	}
	if payload.Name != nil {
		product.Name = *payload.Name
	}
	if payload.Description != nil {
		product.Description = *payload.Description
	}
	if payload.LongDescription != nil {
		product.LongDescription = *payload.LongDescription
	}
	if payload.Price != nil {
		product.Price = *payload.Price
	}
	if payload.Stock != nil {
		product.Stock = *payload.Stock
	}
	if payload.Specifications != nil {
		product.Specifications = *payload.Specifications
	}
	shop.products[id] = product
	c.JSON(http.StatusOK, product)
}

func deleteProduct(c *gin.Context) {
	id, ok := productID(c)
	if !ok {
		return
	}
	shop.mu.Lock()
	defer shop.mu.Unlock()
	if _, exists := shop.products[id]; !exists {
		c.JSON(http.StatusNotFound, gin.H{"detail": "Product not found"})
		return
	}
	delete(shop.products, id)
	delete(shop.cart, id)
	c.Status(http.StatusNoContent)
}

func getCart(c *gin.Context) {
	shop.mu.RLock()
	defer shop.mu.RUnlock()
	c.JSON(http.StatusOK, buildCart())
}

func addToCart(c *gin.Context) {
	var payload CartItemCreate
	if err := c.ShouldBindJSON(&payload); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"detail": err.Error()})
		return
	}
	shop.mu.Lock()
	defer shop.mu.Unlock()
	product, exists := shop.products[payload.ProductID]
	if !exists {
		c.JSON(http.StatusNotFound, gin.H{"detail": "Product not found"})
		return
	}
	quantity := shop.cart[payload.ProductID] + payload.Quantity
	if quantity > product.Stock {
		c.JSON(http.StatusBadRequest, gin.H{"detail": "Requested quantity exceeds available stock"})
		return
	}
	shop.cart[payload.ProductID] = quantity
	c.JSON(http.StatusOK, buildCart())
}

func removeFromCart(c *gin.Context) {
	id, ok := productID(c)
	if !ok {
		return
	}
	shop.mu.Lock()
	defer shop.mu.Unlock()
	if _, exists := shop.cart[id]; !exists {
		c.JSON(http.StatusNotFound, gin.H{"detail": "Product is not in the cart"})
		return
	}
	delete(shop.cart, id)
	c.Status(http.StatusNoContent)
}

func checkout(c *gin.Context) {
	var payload CheckoutRequest
	if err := c.ShouldBindJSON(&payload); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"detail": err.Error()})
		return
	}
	shop.mu.Lock()
	defer shop.mu.Unlock()
	if len(shop.cart) == 0 {
		c.JSON(http.StatusBadRequest, gin.H{"detail": "The cart is empty"})
		return
	}
	cart := buildCart()
	orderItems := make([]OrderItemResponse, 0, len(cart.Items))
	for _, item := range cart.Items {
		product := shop.products[item.ProductID]
		if item.Quantity > product.Stock {
			c.JSON(http.StatusBadRequest, gin.H{"detail": "Requested quantity exceeds available stock"})
			return
		}
		orderItems = append(orderItems, OrderItemResponse{
			ProductID: item.ProductID,
			Name:      item.Name,
			Quantity:  item.Quantity,
			UnitPrice: item.UnitPrice,
			Subtotal:  item.Subtotal,
		})
		product.Stock -= item.Quantity
		shop.products[item.ProductID] = product
	}
	order := OrderResponse{
		ID:              shop.nextOrderID,
		CustomerName:    payload.CustomerName,
		Email:           payload.Email,
		ShippingAddress: payload.ShippingAddress,
		Status:          "confirmed",
		Items:           orderItems,
		Total:           cart.Total,
	}
	shop.nextOrderID++
	shop.orders[order.ID] = order
	shop.cart = make(map[int]int)
	c.JSON(http.StatusCreated, order)
}

func listOrders(c *gin.Context) {
	shop.mu.RLock()
	defer shop.mu.RUnlock()
	orders := make([]OrderResponse, 0, len(shop.orders))
	for id := 1; id < shop.nextOrderID; id++ {
		if order, ok := shop.orders[id]; ok {
			orders = append(orders, order)
		}
	}
	c.JSON(http.StatusOK, orders)
}

func getOrder(c *gin.Context) {
	id, ok := productID(c)
	if !ok {
		return
	}
	shop.mu.RLock()
	order, exists := shop.orders[id]
	shop.mu.RUnlock()
	if !exists {
		c.JSON(http.StatusNotFound, gin.H{"detail": "Order not found"})
		return
	}
	c.JSON(http.StatusOK, order)
}

func buildCart() CartResponse {
	items := make([]CartItemResponse, 0, len(shop.cart))
	total := 0.0
	for id, quantity := range shop.cart {
		product, exists := shop.products[id]
		if !exists {
			continue
		}
		subtotal := roundCurrency(product.Price * float64(quantity))
		items = append(items, CartItemResponse{
			ProductID: id,
			Name:      product.Name,
			Quantity:  quantity,
			UnitPrice: product.Price,
			Subtotal:  subtotal,
		})
		total += subtotal
	}
	return CartResponse{Items: items, Total: roundCurrency(total)}
}

func productID(c *gin.Context) (int, bool) {
	id, err := strconv.Atoi(c.Param("id"))
	if err != nil || id <= 0 {
		c.JSON(http.StatusBadRequest, gin.H{"detail": "Invalid ID"})
		return 0, false
	}
	return id, true
}
