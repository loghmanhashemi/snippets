package main

import (
	"math"
	"sync"
)

type Store struct {
	mu            sync.RWMutex
	products      map[int]Product
	cart          map[int]int
	orders        map[int]OrderResponse
	nextProductID int
	nextOrderID   int
}

var shop = newStore()

func newStore() *Store {
	return &Store{
		products:      make(map[int]Product),
		cart:          make(map[int]int),
		orders:        make(map[int]OrderResponse),
		nextProductID: 14,
		nextOrderID:   1,
	}
}

func resetStore() {
	shop.mu.Lock()
	defer shop.mu.Unlock()
	shop.products = seedProducts()
	shop.cart = make(map[int]int)
	shop.orders = make(map[int]OrderResponse)
	shop.nextProductID = 14
	shop.nextOrderID = 1
}

func seedProducts() map[int]Product {
	products := []Product{
		{1, "Wireless Headphones", "Comfortable everyday headphones", "Soft over-ear cushions and balanced sound make these headphones comfortable for work, travel, and everyday listening.", 79.99, 12, map[string]string{"Connection": "Wireless Bluetooth", "Battery": "Up to 30 hours", "Weight": "240 g", "Color": "Forest black"}},
		{2, "Coffee Mug", "A ceramic mug for your morning coffee", "A sturdy ceramic mug with a comfortable handle and warm, handcrafted feel for coffee, tea, or a quiet morning.", 19.99, 25, map[string]string{"Capacity": "350 ml", "Material": "Glazed ceramic", "Care": "Dishwasher safe", "Color": "Warm ivory"}},
		{3, "Notebook", "A reusable hardcover notebook", "A reusable hardcover notebook with smooth pages, a lay-flat binding, and plenty of room for sketches, plans, and ideas.", 14.50, 30, map[string]string{"Pages": "192", "Size": "A5", "Paper": "FSC-certified 90 gsm", "Binding": "Lay-flat hardcover"}},
		{4, "Minimal Watch", "A clean everyday watch with a soft leather strap", "A refined minimal watch with an easy-to-read face and soft leather strap for comfortable all-day wear.", 49.99, 18, map[string]string{"Case": "38 mm stainless steel", "Movement": "Quartz", "Strap": "Vegetable-tanned leather", "Water resistance": "3 ATM"}},
		{5, "Pocket Camera", "A compact camera for spontaneous adventures", "A compact camera for everyday adventures with simple controls and crisp color.", 129.99, 8, map[string]string{"Sensor": "20 MP", "Lens": "24 mm f/2.8", "Video": "4K at 30 fps", "Storage": "MicroSD"}},
		{6, "City Backpack", "A lightweight daypack with room for everything", "A lightweight city backpack with organized pockets, padded straps, and a clean shape.", 64.50, 16, map[string]string{"Capacity": "18 L", "Material": "Recycled nylon", "Laptop sleeve": "Up to 14 inches", "Weight": "620 g"}},
		{7, "Steel Bottle", "An insulated bottle that keeps drinks just right", "A durable double-wall bottle that keeps drinks cold or warm while fitting easily into a bag.", 24.99, 40, map[string]string{"Capacity": "600 ml", "Material": "Food-grade stainless steel", "Insulation": "Double wall", "Care": "Hand wash"}},
		{8, "Mechanical Keyboard", "A compact keyboard with tactile keys", "A compact mechanical keyboard with tactile switches, quiet operation, and a sturdy frame.", 89.99, 10, map[string]string{"Layout": "75%", "Switches": "Tactile low-noise", "Connection": "USB-C / Bluetooth", "Battery": "Up to 80 hours"}},
		{9, "Desk Lamp", "A warm adjustable lamp for focused work", "An adjustable desk lamp with a warm, focused beam and compact footprint.", 39.99, 14, map[string]string{"Light": "Warm white LED", "Brightness": "Three levels", "Power": "USB-C", "Adjustability": "180-degree arm"}},
		{10, "Desk Plant", "A cheerful little plant for a brighter desk", "A cheerful compact plant that adds fresh color to a desk or shelf.", 22.50, 22, map[string]string{"Plant": "Pothos", "Pot size": "12 cm", "Light": "Indirect light", "Care": "Water every 7-10 days"}},
		{11, "Classic Sunglasses", "Timeless shades with lightweight frames", "Lightweight classic sunglasses with comfortable nose pads and protective lenses.", 34.99, 20, map[string]string{"Lens": "UV400 polarized", "Frame": "Recycled acetate", "Fit": "Medium", "Includes": "Protective case"}},
		{12, "Portable Speaker", "A small speaker with warm, clear sound", "A portable speaker with rich balanced sound, simple controls, and all-day battery.", 54.99, 11, map[string]string{"Output": "20 W", "Battery": "Up to 18 hours", "Connection": "Bluetooth 5.3", "Protection": "IPX5 splash resistant"}},
		{13, "Canvas Tote", "A sturdy everyday tote made for daily errands", "A roomy canvas tote with reinforced handles and durable stitching.", 18.99, 28, map[string]string{"Material": "Organic cotton canvas", "Dimensions": "40 x 38 x 12 cm", "Handles": "Reinforced 28 cm", "Care": "Machine wash cold"}},
	}
	result := make(map[int]Product, len(products))
	for _, product := range products {
		result[product.ID] = product
	}
	return result
}

func roundCurrency(value float64) float64 {
	return math.Round(value*100) / 100
}

func init() {
	resetStore()
}
