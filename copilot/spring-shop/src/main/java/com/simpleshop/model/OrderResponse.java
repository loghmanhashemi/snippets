package com.simpleshop.model;

import java.util.List;

public record OrderResponse(
        int id,
        String customerName,
        String email,
        String shippingAddress,
        String status,
        List<OrderItemResponse> items,
        double total
) {
}
