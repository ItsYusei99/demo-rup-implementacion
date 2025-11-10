package com.example.shop.repo;

import com.example.shop.domain.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryProductRepositoryTest {

    @Test
    void saveAndFind() {
        var repo = new InMemoryProductRepository();
        var prod = new Product(UUID.randomUUID(), "Cafe", new BigDecimal("20.00"));
        repo.save(prod);

        assertTrue(repo.findById(prod.id()).isPresent());
        assertEquals(1, repo.findAll().size());
    }
}
