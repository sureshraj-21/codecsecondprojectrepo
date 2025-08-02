package com.grocerydelivery.util;

import com.grocerydelivery.entity.Item;
import com.grocerydelivery.entity.User;
import com.grocerydelivery.repository.CartRepository;
import com.grocerydelivery.repository.ItemRepository;
import com.grocerydelivery.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SmartCartRecommendationEngine {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ItemRepository itemRepository;

    /**
     * Generate item recommendations based on user's current cart and past orders.
     *
     * @param user the current logged-in user
     * @return a list of recommended items
     */
    public List<Item> recommendItems(User user) {
        // Step 1: Fetch items from user's cart
        List<Item> cartItems = cartRepository.findItemsByUserId(user.getId());

        // Step 2: Fetch frequently bought together items based on past orders
        Set<Item> pastOrderedItems = orderRepository.findItemsByUserId(user.getId());

        // Step 3: Fetch globally popular items (top 10 most ordered)
        List<Item> popularItems = itemRepository.findTop10ByOrderByPurchaseCountDesc();

        // Combine all sources of recommendation
        Set<Item> recommendedItems = new HashSet<>();

        // Logic: If a user has bread in cart, suggest butter or jam (simplified)
        for (Item item : cartItems) {
            List<Item> relatedItems = itemRepository.findRelatedItems(item.getCategory(), item.getId());
            recommendedItems.addAll(relatedItems);
        }

        recommendedItems.addAll(pastOrderedItems);
        recommendedItems.addAll(popularItems);

        // Remove items already in cart
        recommendedItems.removeAll(cartItems);

        // Return top 5 recommendations
        return recommendedItems.stream().limit(5).collect(Collectors.toList());
    }
}
