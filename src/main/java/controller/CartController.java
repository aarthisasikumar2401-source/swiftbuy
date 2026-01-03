package com.ecommerce.swiftbuy.controller;

import com.ecommerce.swiftbuy.model.Cart;
import com.ecommerce.swiftbuy.model.Product;
import com.ecommerce.swiftbuy.repository.CartRepository;
import com.ecommerce.swiftbuy.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class CartController {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    // Display Cart Page
    @GetMapping("/cart")
    public String cartPage(Model model) {
        String userId = "user1"; // Replace with logged-in user
        Optional<Cart> cartOpt = cartRepository.findByUserId(userId);

        List<CartItemView> cartItems = new ArrayList<>();

        if (cartOpt.isPresent()) {
            Cart cart = cartOpt.get();
            for (Cart.CartItem item : cart.getItems()) {
                Optional<Product> productOpt = productRepository.findById(item.getProductId());
                if (productOpt.isPresent()) {
                    Product product = productOpt.get();
                    CartItemView view = new CartItemView();
                    view.setProduct(product);
                    view.setQuantity(item.getQuantity());
                    cartItems.add(view);
                }
            }
        }

        model.addAttribute("cartItems", cartItems);
        return "cart";
    }

    // Proceed to payment page
    @GetMapping("/cart/checkout")
    public String proceedToPayment(Model model) {
        String userId = "user1";
        Optional<Cart> cartOpt = cartRepository.findByUserId(userId);

        double totalAmount = 0;
        if (cartOpt.isPresent()) {
            Cart cart = cartOpt.get();
            for (Cart.CartItem item : cart.getItems()) {
                Optional<Product> productOpt = productRepository.findById(item.getProductId());
                if (productOpt.isPresent()) {
                    totalAmount += productOpt.get().getPrice() * item.getQuantity();
                }
            }
        }
        model.addAttribute("totalAmount", totalAmount);
        return "payment";
    }

    // Inner class to hold Product + Quantity
    public static class CartItemView {
        private Product product;
        private int quantity;

        public Product getProduct() { return product; }
        public void setProduct(Product product) { this.product = product; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}
