package com.grocerydelivery.controller;

import com.grocerydelivery.entity.Item;
import com.grocerydelivery.entity.Order;
import com.grocerydelivery.entity.User;
import com.grocerydelivery.exception.ResourceNotFoundException;
import com.grocerydelivery.repository.ItemRepository;
import com.grocerydelivery.repository.OrderRepository;
import com.grocerydelivery.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    // View all available groceries
    @GetMapping("/items")
    public ResponseEntity<List<Item>> getAvailableItems() {
        List<Item> items = itemRepository.findAll();
        return ResponseEntity.ok(items);
    }

    // Place an order
    @PostMapping("/place-order")
    public ResponseEntity<?> placeOrder(@RequestParam String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));

        Order order = new Order();
        order.setStatus("PENDING");
        order.setOrderDate(LocalDateTime.now());
        order.setUser(user);

        Order savedOrder = orderRepository.save(order);

        return ResponseEntity.ok("Order placed successfully with ID: " + savedOrder.getId());
    }

    // View all orders of a customer
    @GetMapping("/orders/{username}")
    public ResponseEntity<List<Order>> getCustomerOrders(@PathVariable String username) {
        List<Order> orders = orderRepository.findByUser_Username(username);
        return ResponseEntity.ok(orders);
    }

    // Track a specific order status
    @GetMapping("/order-status/{orderId}")
    public ResponseEntity<?> trackOrderStatus(@PathVariable Long orderId) {
        return orderRepository.findById(orderId)
                .map(order -> ResponseEntity.ok("Order Status: " + order.getStatus()))
                .orElse(ResponseEntity.badRequest().body("Order not found"));
    }
}
