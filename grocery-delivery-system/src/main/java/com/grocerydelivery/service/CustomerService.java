package com.grocerydelivery.service;

import com.grocerydelivery.entity.Item;
import com.grocerydelivery.entity.Order;
import com.grocerydelivery.entity.User;
import com.grocerydelivery.exception.ResourceNotFoundException;
import com.grocerydelivery.repository.ItemRepository;
import com.grocerydelivery.repository.OrderRepository;
import com.grocerydelivery.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * View all available grocery items.
     */
    public List<Item> getAvailableItems() {
        return itemRepository.findAll();
    }

    /**
     * Place a new order by username.
     */
    public Order placeOrder(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));

        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING");
        order.setUser(user);

        return orderRepository.save(order);
    }

    /**
     * Get all orders placed by a customer using their username.
     */
    public List<Order> getCustomerOrders(String username) {
        return orderRepository.findByUser_Username(username);
    }

    /**
     * Get the status of an order by its ID.
     */
    public String getOrderStatus(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + orderId));
        return order.getStatus();
    }
}
