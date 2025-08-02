package com.grocerydelivery.service;

import com.grocerydelivery.entity.Item;
import com.grocerydelivery.entity.Order;
import com.grocerydelivery.exception.ResourceNotFoundException;
import com.grocerydelivery.repository.ItemRepository;
import com.grocerydelivery.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private OrderRepository orderRepository;

    // Create new item
    public Item addItem(Item item) {
        return itemRepository.save(item);
    }

    // Update item
    public Item updateItem(Long itemId, Item updatedData) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with ID: " + itemId));

        item.setName(updatedData.getName());
        item.setDescription(updatedData.getDescription());
        item.setPrice(updatedData.getPrice());
        item.setStock(updatedData.getStock());

        return itemRepository.save(item);
    }

    // Delete item
    public void deleteItem(Long itemId) {
        if (!itemRepository.existsById(itemId)) {
            throw new ResourceNotFoundException("Item not found with ID: " + itemId);
        }
        itemRepository.deleteById(itemId);
    }

    // Get all items
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    // Get all orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get specific item
    public Item getItemById(Long itemId) {
        return itemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with ID: " + itemId));
    }
}
