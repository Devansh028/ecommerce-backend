package com.devansh.ecommerce.service;

import com.devansh.ecommerce.exception.CartItemNotFoundException;
import com.devansh.ecommerce.exception.ProductNotFoundException;
import com.devansh.ecommerce.model.CartItem;
import com.devansh.ecommerce.model.Product;
import com.devansh.ecommerce.repository.CartRepository;
import com.devansh.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public CartItem addToCart(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with id: " + productId));

        return cartRepository.findByProduct(product)
                .map(item -> {
                    item.setQuantity(item.getQuantity() + quantity);
                    return cartRepository.save(item);
                })
                .orElseGet(() ->
                        cartRepository.save(new CartItem(product, quantity)));
    }

    public List<CartItem> getCartItems() {
        return cartRepository.findAll();
    }

    public void removeFromCart(Long id) {
        cartRepository.deleteById(id);
    }

    public CartItem updateQuantity(Long id, int quantity) {
        CartItem item = cartRepository.findById(id)
                .orElseThrow(() -> new CartItemNotFoundException("Cart item not found with id: " + id));

        item.setQuantity(quantity);
        return cartRepository.save(item);
    }
}
