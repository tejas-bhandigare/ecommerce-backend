package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.entity.Cart;
import com.example.ecommerce_backend.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    // Add item
    @PostMapping
    public Cart add(@RequestBody Cart cart) {
        return cartService.addToCart(cart);
    }

    // View cart
    @GetMapping("/{userId}")
    public List<Cart> getCart(@PathVariable Long userId) {
        return cartService.getUserCart(userId);
    }

    // Remove item
    @DeleteMapping("/{id}")
    public String remove(@PathVariable Long id) {
        cartService.removeItem(id);
        return "Item removed";
    }
}