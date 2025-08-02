package com.grocerydelivery.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    private Double totalPrice = 0.0;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void setItems(List<CartItem> items) {
        this.items.clear();
        this.totalPrice = 0.0;

        if (items != null) {
            for (CartItem item : items) {
                addItem(item); // use utility method to ensure consistency
            }
        }
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    // Utility methods
    public void addItem(CartItem item) {
        items.add(item);
        item.setCart(this);
        totalPrice += item.getTotalPrice();
    }

    public void removeItem(CartItem item) {
        items.remove(item);
        totalPrice -= item.getTotalPrice();
    }
}
