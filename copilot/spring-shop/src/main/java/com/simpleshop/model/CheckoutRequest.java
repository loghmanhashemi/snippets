package com.simpleshop.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CheckoutRequest(
        @JsonProperty("customer_name") @NotBlank @Size(max = 100) String customerName,
        @Email @NotBlank String email,
        @JsonProperty("shipping_address") @NotBlank @Size(max = 500) String shippingAddress
) {
}
