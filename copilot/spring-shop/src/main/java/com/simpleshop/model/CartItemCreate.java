package com.simpleshop.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Positive;

public record CartItemCreate(
        @JsonProperty("product_id") @Positive int productId,
        @Positive int quantity
) {
}
