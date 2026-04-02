package com.example.ecommerce_backend.controller;
import org.springframework.security.core.Authentication;
import com.example.ecommerce_backend.entity.Order;
import com.example.ecommerce_backend.service.OrderService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

  @PostMapping
public Order placeOrder(@RequestParam String address,
                        Authentication authentication) {
    System.out.println("🔥 ORDER API HIT");

    String email = authentication.getName();
   System.out.println("USER EMAIL = " + email);

    return orderService.placeOrderByEmail(email, address);
}

    @GetMapping("/{userId}")
    public List<Order> getOrders(@PathVariable Long userId) {
        return orderService.getOrders(userId);
    }
}
// @RestController
// @RequestMapping("/orders")
// @RequiredArgsConstructor
// public class OrderController {

//     private final OrderService orderService;

//     @PostMapping

//     public Order placeOrder(@RequestParam String address,
//             Authentication authentication) {

//         String email = authentication.name();

//         return orderService.placeOrderByEmail(email, address);
//     }

//     @GetMapping("/{userId}")
//     @PreAuthorize("hasRole('ADMIN')")
//     public List<Order> getOrders(@PathVariable Long userId) {
//         return orderService.getOrders(userId);
//     }
// }