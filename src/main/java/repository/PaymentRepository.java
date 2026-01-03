package com.ecommerce.swiftbuy.repository;

import com.ecommerce.swiftbuy.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends MongoRepository<Payment, String> {
    List<Payment> findByOrderId(String orderId); // Get payments for a specific order
}
