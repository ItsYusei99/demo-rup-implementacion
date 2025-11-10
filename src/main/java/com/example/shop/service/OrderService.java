package com.example.shop.service;

import com.example.shop.domain.Order;
import com.example.shop.domain.OrderItem;
import com.example.shop.domain.Product;
import com.example.shop.repo.ProductRepository;

import java.util.Map;
import java.util.UUID;

public class OrderService {
    private final ProductRepository products;

    public OrderService(ProductRepository products) {
        this.products = products;
    }

    /** Crea un pedido a partir de un mapa productId->cantidad */
    public Order createOrder(Map<UUID, Integer> cart) {
        var order = new Order(UUID.randomUUID());
        for (var entry : cart.entrySet()) {
            Product p = products.findById(entry.getKey())
                    .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + entry.getKey()));
            int qty = entry.getValue();
            order.addItem(new OrderItem(p, qty));
        }
        return order;
    }
}
