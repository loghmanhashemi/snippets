package com.simpleshop.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.Map;

public record Product(
        int id,
        @NotBlank @Size(max = 100) String name,
        @Size(max = 500) String description,
        @JsonProperty("long_description") @Size(max = 1500) String longDescription,
        @Positive double price,
        @Min(0) int stock,
        Map<String, String> specifications
) {
}
