package com.simpleshop.model;

public record CartItemResponse(
        int productId,
        String name,
        int quantity,
        double unitPrice,
        double subtotal
) {
}
