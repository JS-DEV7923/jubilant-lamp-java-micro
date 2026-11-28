package com.ecommerce.product.DTO;

import java.math.BigDecimal;

public record ProductRequest(
        String name,
        BigDecimal price) {
}