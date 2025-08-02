package com.grocerydelivery.dto;

import java.time.LocalDateTime;
import java.util.List;

public class OrderDTO {

    private Long orderId;
    private Long userId;
    private List<Long> itemIds;
    private double totalAmount;
    private String status; // e.g., "Pending", "Confirmed", "Delivered"
    private LocalDateTime scheduledDelivery;

    // Constructors
    public OrderDTO() {}

    public OrderDTO(Long orderId, Long userId, List<Long> itemIds, double totalAmount, String status, LocalDateTime scheduledDelivery) {
        this.orderId = orderId;
        this.userId = userId;
        this.itemIds = itemIds;
        this.totalAmount = totalAmount;
        this.status = status;
        this.scheduledDelivery = scheduledDelivery;
    }

    // Getters & Setters
    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<Long> getItemIds() {
        return itemIds;
    }

    public void setItemIds(List<Long> itemIds) {
        this.itemIds = itemIds;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getScheduledDelivery() {
        return scheduledDelivery;
    }

    public void setScheduledDelivery(LocalDateTime scheduledDelivery) {
        this.scheduledDelivery = scheduledDelivery;
    }
}
