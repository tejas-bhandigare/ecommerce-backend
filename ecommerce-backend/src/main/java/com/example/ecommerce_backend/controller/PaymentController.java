package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.entity.Order;
import com.example.ecommerce_backend.repository.OrderRepository;
import com.example.ecommerce_backend.service.StripeService;
import com.stripe.model.PaymentIntent;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final StripeService stripeService;
    private final OrderRepository orderRepository;

    @PostMapping("/{orderId}")
    public String makePayment(@PathVariable Long orderId) throws Exception {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Long amount = (long) (order.getTotalPrice() * 100); // ₹ → paisa
if (amount < 50) {
    throw new RuntimeException("Amount must be at least ₹0.50");
}
        PaymentIntent intent = stripeService.createPayment(amount);

        // ✅ Update payment status
        order.setPaymentStatus("PENDING");
        orderRepository.save(order);

        return intent.getClientSecret();
    }
}