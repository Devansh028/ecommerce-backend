package com.devansh.ecommerce.repository;

import com.devansh.ecommerce.model.CartItem;
import com.devansh.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<CartItem, Long> {

    Optional<CartItem> findByProduct(Product product);
}
