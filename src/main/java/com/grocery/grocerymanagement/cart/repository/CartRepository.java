package com.grocery.grocerymanagement.cart.repository;

import com.grocery.grocerymanagement.cart.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUserId(Long userId);
}