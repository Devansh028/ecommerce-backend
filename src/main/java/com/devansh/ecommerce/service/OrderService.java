package com.devansh.ecommerce.service;

import com.devansh.ecommerce.exception.CartEmptyException;
import com.devansh.ecommerce.exception.InsufficientStockException;
import com.devansh.ecommerce.model.*;
import com.devansh.ecommerce.repository.OrderRepository;
import com.devansh.ecommerce.repository.OrderItemRepository;
import com.devansh.ecommerce.repository.CartRepository;
import com.devansh.ecommerce.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public OrderService(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            CartRepository cartRepository,
            ProductRepository productRepository) {

        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public Order placeOrder() {

        List<CartItem> cartItems = cartRepository.findAll();

        if (cartItems.isEmpty()) {
            throw new CartEmptyException("Cannot place Order. Cart is empty.");
        }

        Order order = new Order();
        order = orderRepository.save(order);

        double totalAmount = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : cartItems) {

            Product product = cartItem.getProduct();

            if (product.getQuantity() < cartItem.getQuantity()) {
                throw new InsufficientStockException("Insufficient stock for product: " + product.getName());
            }

            product.setQuantity(product.getQuantity() - cartItem.getQuantity());
            productRepository.save(product);

            double itemTotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()))
                    .doubleValue();

            totalAmount += itemTotal;

            OrderItem orderItem = new OrderItem(
                    order,
                    product,
                    cartItem.getQuantity(),
                    product.getPrice().doubleValue()
            );

            orderItems.add(orderItem);
        }

        orderItemRepository.saveAll(orderItems);

        order.setTotalAmount(totalAmount);
        order.setOrderItems(orderItems);
        orderRepository.save(order);

        cartRepository.deleteAll();

        return order;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
