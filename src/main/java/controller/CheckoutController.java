package com.ecommerce.swiftbuy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CheckoutController {

    @GetMapping("/checkout")
    public String checkoutPage() {
        return "checkout"; // Maps to checkout.html in templates folder
    }
}
