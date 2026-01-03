package com.ecommerce.swiftbuy.controller;

import com.ecommerce.swiftbuy.model.Order;
import com.ecommerce.swiftbuy.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class OrdersController {

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/orders")
    public String ordersPage(Model model) {
        List<Order> orders = orderRepository.findAll();
        model.addAttribute("orders", orders);
        return "orders"; // orders.html
    }
}
