package com.example.shop.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public final class Order {
    private final UUID id;
    private final List<OrderItem> items = new ArrayList<>();

    public Order(UUID id) {
        if (id == null) throw new IllegalArgumentException("id nulo");
        this.id = id;
    }

    public UUID id() { return id; }

    public List<OrderItem> items() { return Collections.unmodifiableList(items); }

    public void addItem(OrderItem item) {
        if (item == null) throw new IllegalArgumentException("item nulo");
        items.add(item);
    }

    public BigDecimal total() {
        return items.stream()
                .map(OrderItem::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
