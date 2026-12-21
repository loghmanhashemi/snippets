package com.simpleshop.store;

import com.simpleshop.model.CartItemResponse;
import com.simpleshop.model.CartResponse;
import com.simpleshop.model.OrderResponse;
import com.simpleshop.model.Product;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class ShopStore {
    private final Map<Integer, Product> products = new LinkedHashMap<>();
    private final Map<Integer, Integer> cart = new LinkedHashMap<>();
    private final Map<Integer, OrderResponse> orders = new LinkedHashMap<>();
    private int nextProductId = 14;
    private int nextOrderId = 1;

    public ShopStore() {
        reset();
    }

    public synchronized void reset() {
        products.clear();
        cart.clear();
        orders.clear();
        nextProductId = 14;
        nextOrderId = 1;
        seedProducts();
    }

    public synchronized List<Product> products() {
        return List.copyOf(products.values());
    }

    public synchronized Product product(int id) {
        return products.get(id);
    }

    public synchronized Product create(Product product) {
        Product stored = withId(product, nextProductId++);
        products.put(stored.id(), stored);
        return stored;
    }

    public synchronized void update(int id, Product product) {
        products.put(id, withId(product, id));
    }

    public synchronized void delete(int id) {
        products.remove(id);
        cart.remove(id);
    }

    public synchronized CartResponse cart() {
        List<CartItemResponse> items = new ArrayList<>();
        double total = 0;
        for (var entry : cart.entrySet()) {
            Product product = products.get(entry.getKey());
            if (product == null) {
                continue;
            }
            double subtotal = round(product.price() * entry.getValue());
            items.add(new CartItemResponse(
                    product.id(), product.name(), entry.getValue(),
                    product.price(), subtotal));
            total += subtotal;
        }
        return new CartResponse(items, round(total));
    }

    public synchronized boolean addToCart(int productId, int quantity) {
        Product product = products.get(productId);
        if (product == null) {
            return false;
        }
        int requested = cart.getOrDefault(productId, 0) + quantity;
        if (requested > product.stock()) {
            return false;
        }
        cart.put(productId, requested);
        return true;
    }

    public synchronized boolean removeFromCart(int productId) {
        return cart.remove(productId) != null;
    }

    public synchronized void placeOrder(OrderResponse order) {
        orders.put(order.id(), order);
        nextOrderId++;
        cart.clear();
    }

    public synchronized int nextOrderId() {
        return nextOrderId;
    }

    public synchronized List<OrderResponse> orders() {
        return List.copyOf(orders.values());
    }

    public synchronized OrderResponse order(int id) {
        return orders.get(id);
    }

    public synchronized void reduceStock(int productId, int quantity) {
        Product product = products.get(productId);
        products.put(productId, new Product(
                product.id(), product.name(), product.description(),
                product.longDescription(), product.price(),
                product.stock() - quantity, product.specifications()));
    }

    private Product withId(Product product, int id) {
        return new Product(id, product.name(), product.description(),
                product.longDescription(), product.price(), product.stock(),
                product.specifications());
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    private void seedProducts() {
        addSeed(new Product(1, "Wireless Headphones", "Comfortable everyday headphones",
                "Soft over-ear cushions and balanced sound make these headphones comfortable for work, travel, and everyday listening.",
                79.99, 12, Map.of("Connection", "Wireless Bluetooth", "Battery", "Up to 30 hours", "Weight", "240 g", "Color", "Forest black")));
        addSeed(new Product(2, "Coffee Mug", "A ceramic mug for your morning coffee",
                "A sturdy ceramic mug with a comfortable handle and warm, handcrafted feel for coffee, tea, or a quiet morning.",
                19.99, 25, Map.of("Capacity", "350 ml", "Material", "Glazed ceramic", "Care", "Dishwasher safe", "Color", "Warm ivory")));
        addSeed(new Product(3, "Notebook", "A reusable hardcover notebook",
                "A reusable hardcover notebook with smooth pages, a lay-flat binding, and plenty of room for sketches, plans, and ideas.",
                14.50, 30, Map.of("Pages", "192", "Size", "A5", "Paper", "FSC-certified 90 gsm", "Binding", "Lay-flat hardcover")));
        addSeed(new Product(4, "Minimal Watch", "A clean everyday watch with a soft leather strap",
                "A refined minimal watch with an easy-to-read face and soft leather strap for comfortable all-day wear.",
                49.99, 18, Map.of("Case", "38 mm stainless steel", "Movement", "Quartz", "Strap", "Vegetable-tanned leather", "Water resistance", "3 ATM")));
        addSeed(new Product(5, "Pocket Camera", "A compact camera for spontaneous adventures",
                "A compact camera for everyday adventures with simple controls and crisp color.",
                129.99, 8, Map.of("Sensor", "20 MP", "Lens", "24 mm f/2.8", "Video", "4K at 30 fps", "Storage", "MicroSD")));
        addSeed(new Product(6, "City Backpack", "A lightweight daypack with room for everything",
                "A lightweight city backpack with organized pockets, padded straps, and a clean shape.",
                64.50, 16, Map.of("Capacity", "18 L", "Material", "Recycled nylon", "Laptop sleeve", "Up to 14 inches", "Weight", "620 g")));
        addSeed(new Product(7, "Steel Bottle", "An insulated bottle that keeps drinks just right",
                "A durable double-wall bottle that keeps drinks cold or warm while fitting easily into a bag.",
                24.99, 40, Map.of("Capacity", "600 ml", "Material", "Food-grade stainless steel", "Insulation", "Double wall", "Care", "Hand wash")));
        addSeed(new Product(8, "Mechanical Keyboard", "A compact keyboard with tactile keys",
                "A compact mechanical keyboard with tactile switches, quiet operation, and a sturdy frame.",
                89.99, 10, Map.of("Layout", "75%", "Switches", "Tactile low-noise", "Connection", "USB-C / Bluetooth", "Battery", "Up to 80 hours")));
        addSeed(new Product(9, "Desk Lamp", "A warm adjustable lamp for focused work",
                "An adjustable desk lamp with a warm, focused beam and compact footprint.",
                39.99, 14, Map.of("Light", "Warm white LED", "Brightness", "Three levels", "Power", "USB-C", "Adjustability", "180-degree arm")));
        addSeed(new Product(10, "Desk Plant", "A cheerful little plant for a brighter desk",
                "A cheerful compact plant that adds fresh color to a desk or shelf.",
                22.50, 22, Map.of("Plant", "Pothos", "Pot size", "12 cm", "Light", "Indirect light", "Care", "Water every 7-10 days")));
        addSeed(new Product(11, "Classic Sunglasses", "Timeless shades with lightweight frames",
                "Lightweight classic sunglasses with comfortable nose pads and protective lenses.",
                34.99, 20, Map.of("Lens", "UV400 polarized", "Frame", "Recycled acetate", "Fit", "Medium", "Includes", "Protective case")));
        addSeed(new Product(12, "Portable Speaker", "A small speaker with warm, clear sound",
                "A portable speaker with rich balanced sound, simple controls, and all-day battery.",
                54.99, 11, Map.of("Output", "20 W", "Battery", "Up to 18 hours", "Connection", "Bluetooth 5.3", "Protection", "IPX5 splash resistant")));
        addSeed(new Product(13, "Canvas Tote", "A sturdy everyday tote made for daily errands",
                "A roomy canvas tote with reinforced handles and durable stitching.",
                18.99, 28, Map.of("Material", "Organic cotton canvas", "Dimensions", "40 x 38 x 12 cm", "Handles", "Reinforced 28 cm", "Care", "Machine wash cold")));
    }

    private void addSeed(Product product) {
        products.put(product.id(), product);
    }
}
