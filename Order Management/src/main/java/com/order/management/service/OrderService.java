package com.order.management.service;

import com.order.management.entity.Order;
import com.order.management.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Order createOrder(Order order) {
        // Business Logic Validation
        if (order.getTotalAmount() == null || order.getTotalAmount() <= 0) {
            throw new RuntimeException("Validation Failed: Total Amount must be greater than 0");
        }
        if (order.getCustomerId() == null) {
            throw new RuntimeException("Validation Failed: Customer ID is required");
        }

        System.out.println(">>> ATTEMPTING DB SAVE: Customer " + order.getCustomerId());
        Order saved = orderRepository.save(order);
        System.out.println(">>> SUCCESS! Order created with ID: " + saved.getOrderId());
        return saved;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public Order updateOrderStatus(Long id, Order.OrderStatus status) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    public List<Order> getOrdersByCustomerId(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
