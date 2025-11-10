package com.example.shop.domain;

import java.math.BigDecimal;

public record OrderItem(Product product, int quantity) {
    public OrderItem {
        if (product == null) throw new IllegalArgumentException("Producto nulo");
        if (quantity <= 0) throw new IllegalArgumentException("Cantidad inválida");
    }
    public BigDecimal lineTotal() {
        return product.price().multiply(BigDecimal.valueOf(quantity));
    }
}
