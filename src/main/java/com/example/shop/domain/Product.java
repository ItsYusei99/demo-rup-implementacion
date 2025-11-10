package com.example.shop.domain;

import java.math.BigDecimal;
import java.util.UUID;

public record Product(UUID id, String name, BigDecimal price) {
    public Product {
        if (id == null || name == null || price == null) throw new IllegalArgumentException("Campos nulos");
        if (price.signum() < 0) throw new IllegalArgumentException("Precio negativo");
    }
}
