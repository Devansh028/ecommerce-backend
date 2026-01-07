package com.devansh.ecommerce.controller;

import com.devansh.ecommerce.model.CartItem;
import com.devansh.ecommerce.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public CartItem addToCart(
            @RequestParam Long productId,
            @RequestParam int quantity) {
        return cartService.addToCart(productId, quantity);
    }

    @GetMapping
    public List<CartItem> viewCart() {
        return cartService.getCartItems();
    }

    @DeleteMapping("/{id}")
    public void removeItem(@PathVariable Long id) {
        cartService.removeFromCart(id);
    }

    @PutMapping("/{id}")
    public CartItem updateQuantity(
            @PathVariable Long id,
            @RequestParam int quantity) {
        return cartService.updateQuantity(id, quantity);
    }
}
