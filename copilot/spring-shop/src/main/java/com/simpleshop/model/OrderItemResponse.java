package com.simpleshop.model;

public record OrderItemResponse(
        int productId,
        String name,
        int quantity,
        double unitPrice,
        double subtotal
) {
}
