package com.example.ecommerce_backend.service;

import com.example.ecommerce_backend.entity.Cart;
import com.example.ecommerce_backend.entity.Order;
import com.example.ecommerce_backend.entity.Product;
import com.example.ecommerce_backend.entity.User;
import com.example.ecommerce_backend.repository.CartRepository;
import com.example.ecommerce_backend.repository.OrderRepository;
import com.example.ecommerce_backend.repository.ProductRepository;
import com.example.ecommerce_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public Order placeOrderByEmail(String email, String address) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Long userId = user.getId();

List<Cart> cartItems = cartRepository.findByUserId(userId);

// double total = 0;

// for (Cart item : cartItems) {
//     total += item.getQuantity() * 1000;
// }

double total = 0;

Order order = new Order();

for (Cart item : cartItems) {
    Product product = productRepository.findById(item.getProductId())
            .orElseThrow(() -> new RuntimeException("Product not found"));

    total += product.getPrice() * item.getQuantity();
}

order.setTotalPrice(total);
        order.setUserId(userId);
        order.setTotalPrice(100);
        order.setStatus("PLACED");
        order.setAddress(address);
        order.setPaymentStatus("PENDING"); // ✅ IMPORTANT
        Order savedOrder = orderRepository.save(order);

        cartRepository.deleteAll(cartItems);

        List<Long> productIds = cartItems.stream()
            .map(Cart::getProductId)
            .toList();

        order.setProductIds(productIds);

        return savedOrder;
    }



    
    // public Order placeOrder(Long userId, String address) {

    // List<Cart> cartItems = cartRepository.findByUserId(userId);

    // double total = 0;

    // for (Cart item : cartItems) {
    // total += item.getQuantity() * 1000; // dummy price logic
    // }

    // Order order = new Order();
    // order.setUserId(userId);
    // order.setTotalPrice(total);
    // order.setStatus("PENDING");
    // order.setAddress(address);

    // Order savedOrder = orderRepository.save(order);

    // // Clear cart
    // cartRepository.deleteAll(cartItems);

    // return savedOrder;
    // }

    public List<Order> getOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    
}