package com.example.shop.service;

import com.example.shop.domain.Product;
import com.example.shop.repo.InMemoryProductRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {

    @Test
    void createOrder_computesTotal() {
        var repo = new InMemoryProductRepository();
        var p1 = new Product(UUID.randomUUID(), "Te", new BigDecimal("10.00"));
        var p2 = new Product(UUID.randomUUID(), "Pan", new BigDecimal("5.50"));
        repo.save(p1);
        repo.save(p2);
        var service = new OrderService(repo);

        var order = service.createOrder(Map.of(p1.id(), 3, p2.id(), 2));
        assertEquals(new BigDecimal("36.00"), order.total(), "Total esperado 3*10 + 2*5.5 = 36.00");
        assertEquals(2, order.items().size());
    }

    @Test
    void createOrder_throwsOnMissingProduct() {
        var repo = new InMemoryProductRepository();
        var service = new OrderService(repo);
        var missing = UUID.randomUUID();
        assertThrows(IllegalArgumentException.class, () -> service.createOrder(Map.of(missing, 1)));
    }
}
