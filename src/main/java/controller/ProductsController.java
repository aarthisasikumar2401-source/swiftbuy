package com.ecommerce.swiftbuy.controller;

import com.ecommerce.swiftbuy.model.Cart;
import com.ecommerce.swiftbuy.model.Product;
import com.ecommerce.swiftbuy.repository.CartRepository;
import com.ecommerce.swiftbuy.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class ProductsController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CartRepository cartRepository;

    @GetMapping("/products")
    public String productsPage(Model model) {
        List<Product> products = productRepository.findAll();
        model.addAttribute("products", products);
        return "products";
    }

    // Add product to cart
    @PostMapping("/cart/add/{productId}")
    public String addToCart(@PathVariable String productId) {
        String userId = "user1"; // Replace with logged-in user
        Optional<Cart> cartOpt = cartRepository.findByUserId(userId);
        Cart cart;
        if (cartOpt.isPresent()) {
            cart = cartOpt.get();
        } else {
            cart = new Cart();
            cart.setUserId(userId);
            cart.setItems(new ArrayList<>());
        }

        // Check if product already in cart
        boolean found = false;
        for (Cart.CartItem item : cart.getItems()) {
            if (item.getProductId().equals(productId)) {
                item.setQuantity(item.getQuantity() + 1); // Increase quantity
                found = true;
                break;
            }
        }
        if (!found) {
            Cart.CartItem newItem = new Cart.CartItem();
            newItem.setProductId(productId);
            newItem.setQuantity(1);
            cart.getItems().add(newItem);
        }

        cartRepository.save(cart);

        return "redirect:/cart"; // Go to cart page
    }
}
