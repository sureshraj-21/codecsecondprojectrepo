package com.grocerydelivery.service;

import com.grocerydelivery.entity.Cart;
import com.grocerydelivery.entity.CartItemRequest;
import com.grocerydelivery.entity.Item;
import com.grocerydelivery.entity.User;
import com.grocerydelivery.exception.ResourceNotFoundException;
import com.grocerydelivery.repository.CartRepository;
import com.grocerydelivery.repository.ItemRepository;
import com.grocerydelivery.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private UserRepository userRepository;

    // Add item to cart
    public Cart addItemToCart(String username, Long itemId, int quantity) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with ID: " + itemId));

        if (item.getStock() < quantity) {
            throw new RuntimeException("Insufficient stock for item: " + item.getName());
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    newCart.setItems(new ArrayList<>());
                    return newCart;
                });

        for (int i = 0; i < quantity; i++) {
            cart.getItems().add(item);
        }

        return cartRepository.save(cart);
    }

    // Remove all occurrences of an item from cart
    public Cart removeItemFromCart(String username, Long itemId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + username));

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with ID: " + itemId));

        cart.getItems().removeIf(cartItem -> cartItem.getId().equals(item.getId()));
        return cartRepository.save(cart);
    }

    // Get user's cart
    public Cart getCart(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        return cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + username));
    }

    // Clear cart (after placing an order)
    public void clearCart(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + username));

        cart.getItems().clear();
        cartRepository.save(cart);
    }

    public Object addItemToCart(CartItemRequest request) {
        return null;
    }

    public Object removeItemFromCart(CartItemRequest request) {
        return null;
    }

    public Cart viewCart(Long customerId) {
        return null;
    }

    public void clearCart(Long customerId) {
    }
}
