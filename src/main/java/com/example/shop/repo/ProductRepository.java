package com.example.shop.repo;

import com.example.shop.domain.Product;
import java.util.*;

public interface ProductRepository {
    Product save(Product p);
    Optional<Product> findById(UUID id);
    List<Product> findAll();
}
