package com.ecommerce.swiftbuy.controller;

import com.ecommerce.swiftbuy.model.Cart;
import com.ecommerce.swiftbuy.model.Order;
import com.ecommerce.swiftbuy.model.Payment;
import com.ecommerce.swiftbuy.repository.CartRepository;
import com.ecommerce.swiftbuy.repository.OrderRepository;
import com.ecommerce.swiftbuy.repository.PaymentRepository;
import com.ecommerce.swiftbuy.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class PaymentController {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    // Process payment and create order
    @PostMapping("/payment/process")
    public String processPayment(@RequestParam String paymentMethod) {

        String userId = "user1"; // Replace with logged-in user
        Optional<Cart> cartOpt = cartRepository.findByUserId(userId);
        if (cartOpt.isEmpty()) return "redirect:/cart";

        Cart cart = cartOpt.get();

        // 1️⃣ Calculate total amount
        double totalAmount = 0;
        for (Cart.CartItem item : cart.getItems()) {
            totalAmount += productRepository.findById(item.getProductId()).get().getPrice() * item.getQuantity();
        }

        // 2️⃣ Save Payment
        Payment payment = new Payment();
        payment.setAmount(totalAmount);
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentDate(LocalDateTime.now());
        paymentRepository.save(payment);

        // 3️⃣ Save Order
        Order order = new Order();
        order.setUserId(userId);
        List<Order.OrderItem> orderItems = new ArrayList<>();
        for (Cart.CartItem item : cart.getItems()) {
            Order.OrderItem oItem = new Order.OrderItem();
            oItem.setProductId(item.getProductId());
            oItem.setQuantity(item.getQuantity());
            oItem.setPrice(productRepository.findById(item.getProductId()).get().getPrice());
            orderItems.add(oItem);
        }
        order.setItems(orderItems);
        order.setTotalAmount(totalAmount);
        order.setStatus("PENDING");
        order.setOrderDate(LocalDateTime.now());
        orderRepository.save(order);

        // 4️⃣ Clear cart
        cart.setItems(new ArrayList<>());
        cartRepository.save(cart);

        // 5️⃣ Redirect to checkout page
        return "redirect:/checkout";
    }
}
