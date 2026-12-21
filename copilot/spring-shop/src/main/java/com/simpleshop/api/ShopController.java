package com.simpleshop.api;

import com.simpleshop.model.*;
import com.simpleshop.store.ShopStore;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ShopController {
    private final ShopStore store;

    public ShopController(ShopStore store) {
        this.store = store;
    }

    @GetMapping("/health")
    public Object health() {
        return java.util.Map.of("status", "ok", "environment",
                System.getenv().getOrDefault("ENVIRONMENT", "development"));
    }

    @GetMapping("/products")
    public List<Product> products() {
        return store.products();
    }

    @PostMapping("/products")
    public ResponseEntity<Product> create(@Valid @RequestBody Product product) {
        Product created = store.create(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Product> product(@PathVariable int id) {
        Product product = store.product(id);
        return product == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(product);
    }

    @PatchMapping("/products/{id}")
    public ResponseEntity<Product> update(@PathVariable int id,
                                          @Valid @RequestBody ProductUpdate update) {
        Product current = store.product(id);
        if (current == null) {
            return ResponseEntity.notFound().build();
        }
        Product updated = new Product(id,
                update.name() == null ? current.name() : update.name(),
                update.description() == null ? current.description() : update.description(),
                update.longDescription() == null ? current.longDescription() : update.longDescription(),
                update.price() == null ? current.price() : update.price(),
                update.stock() == null ? current.stock() : update.stock(),
                update.specifications() == null ? current.specifications() : update.specifications());
        store.update(id, updated);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        if (store.product(id) == null) {
            return ResponseEntity.notFound().build();
        }
        store.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/cart")
    public CartResponse cart() {
        return store.cart();
    }

    @PostMapping("/cart/items")
    public ResponseEntity<?> addToCart(@Valid @RequestBody CartItemCreate payload) {
        if (store.product(payload.productId()) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(java.util.Map.of("detail", "Product not found"));
        }
        if (!store.addToCart(payload.productId(), payload.quantity())) {
            return ResponseEntity.badRequest()
                    .body(java.util.Map.of("detail", "Requested quantity exceeds available stock"));
        }
        return ResponseEntity.ok(store.cart());
    }

    @DeleteMapping("/cart/items/{id}")
    public ResponseEntity<Void> removeFromCart(@PathVariable int id) {
        return store.removeFromCart(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @PostMapping("/orders/checkout")
    public ResponseEntity<?> checkout(@Valid @RequestBody CheckoutRequest payload) {
        CartResponse cart = store.cart();
        if (cart.items().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(java.util.Map.of("detail", "The cart is empty"));
        }
        List<OrderItemResponse> orderItems = new ArrayList<>();
        for (CartItemResponse item : cart.items()) {
            Product product = store.product(item.productId());
            if (item.quantity() > product.stock()) {
                return ResponseEntity.badRequest()
                        .body(java.util.Map.of("detail", "Requested quantity exceeds available stock"));
            }
            orderItems.add(new OrderItemResponse(item.productId(), item.name(),
                    item.quantity(), item.unitPrice(), item.subtotal()));
            store.reduceStock(item.productId(), item.quantity());
        }
        OrderResponse order = new OrderResponse(store.nextOrderId(),
                payload.customerName(), payload.email(), payload.shippingAddress(),
                "confirmed", orderItems, cart.total());
        store.placeOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @GetMapping("/orders")
    public List<OrderResponse> orders() {
        return store.orders();
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<OrderResponse> order(@PathVariable int id) {
        OrderResponse order = store.order(id);
        return order == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(order);
    }
}
