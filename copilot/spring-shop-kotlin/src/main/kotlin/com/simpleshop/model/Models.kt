package com.simpleshop.model

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.Size

data class Product(
    val id: Int = 0,
    @field:NotBlank @field:Size(max = 100) val name: String,
    @field:Size(max = 500) val description: String? = null,
    @field:JsonProperty("long_description")
    @field:Size(max = 1500) val longDescription: String = "",
    @field:Positive val price: Double,
    @field:Min(0) val stock: Int,
    val specifications: Map<String, String> = emptyMap(),
)

data class ProductUpdate(
    @field:Size(min = 1, max = 100) val name: String? = null,
    @field:Size(max = 500) val description: String? = null,
    @field:JsonProperty("long_description")
    @field:Size(max = 1500) val longDescription: String? = null,
    @field:Positive val price: Double? = null,
    @field:Min(0) val stock: Int? = null,
    val specifications: Map<String, String>? = null,
)

data class CartItemCreate(
    @field:JsonProperty("product_id") @field:Positive val productId: Int,
    @field:Positive val quantity: Int,
)

data class CartItemResponse(
    val productId: Int,
    val name: String,
    val quantity: Int,
    val unitPrice: Double,
    val subtotal: Double,
)

data class CartResponse(
    val items: List<CartItemResponse>,
    val total: Double,
)

data class CheckoutRequest(
    @field:JsonProperty("customer_name")
    @field:NotBlank @field:Size(max = 100) val customerName: String,
    @field:Email @field:NotBlank val email: String,
    @field:JsonProperty("shipping_address")
    @field:NotBlank @field:Size(max = 500) val shippingAddress: String,
)

data class OrderItemResponse(
    val productId: Int,
    val name: String,
    val quantity: Int,
    val unitPrice: Double,
    val subtotal: Double,
)

data class OrderResponse(
    val id: Int,
    val customerName: String,
    val email: String,
    val shippingAddress: String,
    val status: String,
    val items: List<OrderItemResponse>,
    val total: Double,
)
