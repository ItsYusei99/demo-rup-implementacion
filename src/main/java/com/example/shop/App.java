package com.example.shop;

import com.example.shop.domain.Product;
import com.example.shop.repo.InMemoryProductRepository;
import com.example.shop.service.OrderService;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

public class App {
    public static void main(String[] args) {
        var repo = new InMemoryProductRepository();
        Product coffee = new Product(UUID.randomUUID(), "Café Americano", new BigDecimal("45.00"));
        Product cookie = new Product(UUID.randomUUID(), "Galleta", new BigDecimal("12.50"));
        repo.save(coffee);
        repo.save(cookie);

        var service = new OrderService(repo);
        var order = service.createOrder(Map.of(coffee.id(), 2, cookie.id(), 3));
        System.out.println("Total del pedido: $" + order.total());
        System.out.println("Items: " + order.items().size());
        System.out.println("Demo OK");
    }
}
