package com.simpleshop.model;

import java.util.List;

public record CartResponse(List<CartItemResponse> items, double total) {
}
