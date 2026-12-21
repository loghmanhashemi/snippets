package com.simpleshop.api

import com.simpleshop.model.*
import com.simpleshop.store.ShopStore
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1")
class ShopController(private val store: ShopStore) {
    @GetMapping("/health")
    fun health(): Map<String, String> = mapOf(
        "status" to "ok",
        "environment" to (System.getenv("ENVIRONMENT") ?: "development"),
    )

    @GetMapping("/products")
    fun products(): List<Product> = store.products()

    @PostMapping("/products")
    fun create(@Valid @RequestBody product: Product): ResponseEntity<Product> =
        ResponseEntity.status(HttpStatus.CREATED).body(store.create(product))

    @GetMapping("/products/{id}")
    fun product(@PathVariable id: Int): ResponseEntity<Product> =
        store.product(id)?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()

    @PatchMapping("/products/{id}")
    fun update(
        @PathVariable id: Int,
        @Valid @RequestBody update: ProductUpdate,
    ): ResponseEntity<Product> {
        val current = store.product(id) ?: return ResponseEntity.notFound().build()
        val updated = current.copy(
            name = update.name ?: current.name,
            description = update.description ?: current.description,
            longDescription = update.longDescription ?: current.longDescription,
            price = update.price ?: current.price,
            stock = update.stock ?: current.stock,
            specifications = update.specifications ?: current.specifications,
        )
        store.update(id, updated)
        return ResponseEntity.ok(updated)
    }

    @DeleteMapping("/products/{id}")
    fun delete(@PathVariable id: Int): ResponseEntity<Void> {
        if (store.product(id) == null) return ResponseEntity.notFound().build()
        store.delete(id)
        return ResponseEntity.noContent().build()
    }

    @GetMapping("/cart")
    fun cart(): CartResponse = store.cart()

    @PostMapping("/cart/items")
    fun addToCart(@Valid @RequestBody payload: CartItemCreate): ResponseEntity<*> {
        if (store.product(payload.productId) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(mapOf("detail" to "Product not found"))
        }
        if (!store.addToCart(payload.productId, payload.quantity)) {
            return ResponseEntity.badRequest()
                .body(mapOf("detail" to "Requested quantity exceeds available stock"))
        }
        return ResponseEntity.ok(store.cart())
    }

    @DeleteMapping("/cart/items/{id}")
    fun removeFromCart(@PathVariable id: Int): ResponseEntity<Void> =
        if (store.removeFromCart(id)) ResponseEntity.noContent().build()
        else ResponseEntity.notFound().build()

    @PostMapping("/orders/checkout")
    fun checkout(@Valid @RequestBody payload: CheckoutRequest): ResponseEntity<*> {
        val cart = store.cart()
        if (cart.items.isEmpty()) {
            return ResponseEntity.badRequest()
                .body(mapOf("detail" to "The cart is empty"))
        }
        val orderItems = cart.items.map { item ->
            val product = store.product(item.productId)
                ?: return ResponseEntity.notFound().build<Any>()
            if (item.quantity > product.stock) {
                return ResponseEntity.badRequest()
                    .body(mapOf("detail" to "Requested quantity exceeds available stock"))
            }
            store.reduceStock(item.productId, item.quantity)
            OrderItemResponse(
                item.productId, item.name, item.quantity,
                item.unitPrice, item.subtotal,
            )
        }
        val order = OrderResponse(
            id = store.nextOrderId(),
            customerName = payload.customerName,
            email = payload.email,
            shippingAddress = payload.shippingAddress,
            status = "confirmed",
            items = orderItems,
            total = cart.total,
        )
        store.placeOrder(order)
        return ResponseEntity.status(HttpStatus.CREATED).body(order)
    }

    @GetMapping("/orders")
    fun orders(): List<OrderResponse> = store.orders()

    @GetMapping("/orders/{id}")
    fun order(@PathVariable id: Int): ResponseEntity<OrderResponse> =
        store.order(id)?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()
}
