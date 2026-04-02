package com.example.ecommerce_backend.repository;

import com.example.ecommerce_backend.entity.Cart;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {


    // List<Cart> findByUser(User user);
    List<Cart> findByUserId(Long userId);
}