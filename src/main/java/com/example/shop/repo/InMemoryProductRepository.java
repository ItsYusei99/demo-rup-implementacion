package com.example.shop.repo;

import com.example.shop.domain.Product;

import java.util.*;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<UUID, Product> data = new HashMap<>();

    @Override
    public Product save(Product p) {
        data.put(p.id(), p);
        return p;
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(data.values());
    }
}
