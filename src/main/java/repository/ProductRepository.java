package com.ecommerce.swiftbuy.repository;

import com.ecommerce.swiftbuy.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    // Optional: find products by name containing keyword
    // List<Product> findByNameContainingIgnoreCase(String keyword);
}
