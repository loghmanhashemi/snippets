package com.simpleshop.store

import com.simpleshop.model.*
import org.springframework.stereotype.Component
import java.util.LinkedHashMap
import kotlin.math.round

@Component
class ShopStore {
    private val products = LinkedHashMap<Int, Product>()
    private val cart = LinkedHashMap<Int, Int>()
    private val orders = LinkedHashMap<Int, OrderResponse>()
    private var nextProductId = 14
    private var nextOrderId = 1

    init {
        reset()
    }

    @Synchronized
    fun reset() {
        products.clear()
        cart.clear()
        orders.clear()
        nextProductId = 14
        nextOrderId = 1
        seedProducts()
    }

    @Synchronized
    fun products(): List<Product> = products.values.toList()

    @Synchronized
    fun product(id: Int): Product? = products[id]

    @Synchronized
    fun create(product: Product): Product {
        val stored = product.copy(id = nextProductId++)
        products[stored.id] = stored
        return stored
    }

    @Synchronized
    fun update(id: Int, product: Product) {
        products[id] = product.copy(id = id)
    }

    @Synchronized
    fun delete(id: Int) {
        products.remove(id)
        cart.remove(id)
    }

    @Synchronized
    fun cart(): CartResponse {
        var total = 0.0
        val items = cart.mapNotNull { (id, quantity) ->
            val product = products[id] ?: return@mapNotNull null
            val subtotal = currency(product.price * quantity)
            total += subtotal
            CartItemResponse(
                productId = product.id,
                name = product.name,
                quantity = quantity,
                unitPrice = product.price,
                subtotal = subtotal,
            )
        }
        return CartResponse(items, currency(total))
    }

    @Synchronized
    fun addToCart(productId: Int, quantity: Int): Boolean {
        val product = products[productId] ?: return false
        val requested = cart.getOrDefault(productId, 0) + quantity
        if (requested > product.stock) return false
        cart[productId] = requested
        return true
    }

    @Synchronized
    fun removeFromCart(productId: Int): Boolean = cart.remove(productId) != null

    @Synchronized
    fun nextOrderId(): Int = nextOrderId

    @Synchronized
    fun placeOrder(order: OrderResponse) {
        orders[order.id] = order
        nextOrderId++
        cart.clear()
    }

    @Synchronized
    fun orders(): List<OrderResponse> = orders.values.toList()

    @Synchronized
    fun order(id: Int): OrderResponse? = orders[id]

    @Synchronized
    fun reduceStock(productId: Int, quantity: Int) {
        val product = products[productId] ?: return
        products[productId] = product.copy(stock = product.stock - quantity)
    }

    private fun currency(value: Double): Double = round(value * 100) / 100

    private fun seedProducts() {
        listOf(
            Product(1, "Wireless Headphones", "Comfortable everyday headphones",
                "Soft over-ear cushions and balanced sound make these headphones comfortable for work, travel, and everyday listening.",
                79.99, 12, mapOf("Connection" to "Wireless Bluetooth", "Battery" to "Up to 30 hours", "Weight" to "240 g", "Color" to "Forest black")),
            Product(2, "Coffee Mug", "A ceramic mug for your morning coffee",
                "A sturdy ceramic mug with a comfortable handle and warm, handcrafted feel for coffee, tea, or a quiet morning.",
                19.99, 25, mapOf("Capacity" to "350 ml", "Material" to "Glazed ceramic", "Care" to "Dishwasher safe", "Color" to "Warm ivory")),
            Product(3, "Notebook", "A reusable hardcover notebook",
                "A reusable hardcover notebook with smooth pages, a lay-flat binding, and plenty of room for sketches, plans, and ideas.",
                14.50, 30, mapOf("Pages" to "192", "Size" to "A5", "Paper" to "FSC-certified 90 gsm", "Binding" to "Lay-flat hardcover")),
            Product(4, "Minimal Watch", "A clean everyday watch with a soft leather strap",
                "A refined minimal watch with an easy-to-read face and soft leather strap for comfortable all-day wear.",
                49.99, 18, mapOf("Case" to "38 mm stainless steel", "Movement" to "Quartz", "Strap" to "Vegetable-tanned leather", "Water resistance" to "3 ATM")),
            Product(5, "Pocket Camera", "A compact camera for spontaneous adventures",
                "A compact camera for everyday adventures with simple controls and crisp color.",
                129.99, 8, mapOf("Sensor" to "20 MP", "Lens" to "24 mm f/2.8", "Video" to "4K at 30 fps", "Storage" to "MicroSD")),
            Product(6, "City Backpack", "A lightweight daypack with room for everything",
                "A lightweight city backpack with organized pockets, padded straps, and a clean shape.",
                64.50, 16, mapOf("Capacity" to "18 L", "Material" to "Recycled nylon", "Laptop sleeve" to "Up to 14 inches", "Weight" to "620 g")),
            Product(7, "Steel Bottle", "An insulated bottle that keeps drinks just right",
                "A durable double-wall bottle that keeps drinks cold or warm while fitting easily into a bag.",
                24.99, 40, mapOf("Capacity" to "600 ml", "Material" to "Food-grade stainless steel", "Insulation" to "Double wall", "Care" to "Hand wash")),
            Product(8, "Mechanical Keyboard", "A compact keyboard with tactile keys",
                "A compact mechanical keyboard with tactile switches, quiet operation, and a sturdy frame.",
                89.99, 10, mapOf("Layout" to "75%", "Switches" to "Tactile low-noise", "Connection" to "USB-C / Bluetooth", "Battery" to "Up to 80 hours")),
            Product(9, "Desk Lamp", "A warm adjustable lamp for focused work",
                "An adjustable desk lamp with a warm, focused beam and compact footprint.",
                39.99, 14, mapOf("Light" to "Warm white LED", "Brightness" to "Three levels", "Power" to "USB-C", "Adjustability" to "180-degree arm")),
            Product(10, "Desk Plant", "A cheerful little plant for a brighter desk",
                "A cheerful compact plant that adds fresh color to a desk or shelf.",
                22.50, 22, mapOf("Plant" to "Pothos", "Pot size" to "12 cm", "Light" to "Indirect light", "Care" to "Water every 7-10 days")),
            Product(11, "Classic Sunglasses", "Timeless shades with lightweight frames",
                "Lightweight classic sunglasses with comfortable nose pads and protective lenses.",
                34.99, 20, mapOf("Lens" to "UV400 polarized", "Frame" to "Recycled acetate", "Fit" to "Medium", "Includes" to "Protective case")),
            Product(12, "Portable Speaker", "A small speaker with warm, clear sound",
                "A portable speaker with rich balanced sound, simple controls, and all-day battery.",
                54.99, 11, mapOf("Output" to "20 W", "Battery" to "Up to 18 hours", "Connection" to "Bluetooth 5.3", "Protection" to "IPX5 splash resistant")),
            Product(13, "Canvas Tote", "A sturdy everyday tote made for daily errands",
                "A roomy canvas tote with reinforced handles and durable stitching.",
                18.99, 28, mapOf("Material" to "Organic cotton canvas", "Dimensions" to "40 x 38 x 12 cm", "Handles" to "Reinforced 28 cm", "Care" to "Machine wash cold")),
        ).forEach { products[it.id] = it }
    }
}
