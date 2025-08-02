package com.grocerydelivery.service;

import com.grocerydelivery.entity.Bill;
import com.grocerydelivery.entity.Order;
import com.grocerydelivery.exception.ResourceNotFoundException;
import com.grocerydelivery.repository.BillRepository;
import com.grocerydelivery.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private OrderRepository orderRepository;

    // Generate bill for an order
    public Bill generateBill(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + orderId));

        if (billRepository.existsByOrderId(orderId)) {
            throw new RuntimeException("Bill already generated for this order.");
        }

        // Demo fixed price – in real apps, total is calculated from items/cart
        double totalAmount = 500.00;

        Bill bill = new Bill();
        bill.setOrder(order);
        bill.setGeneratedAt(LocalDateTime.now());
        bill.setTotalAmount(totalAmount);

        return billRepository.save(bill);
    }

    // Get bill by ID
    public Bill getBillById(Long billId) {
        return billRepository.findById(billId)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found with ID: " + billId));
    }

    // Get all bills
    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }
}
