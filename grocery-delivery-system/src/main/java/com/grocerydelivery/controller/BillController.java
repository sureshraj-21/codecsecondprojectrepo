package com.grocerydelivery.controller;

import com.grocerydelivery.entity.Bill;
import com.grocerydelivery.entity.Order;
import com.grocerydelivery.repository.BillRepository;
import com.grocerydelivery.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bill")
public class BillController {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private OrderRepository orderRepository;

    // Generate a bill for a given order
    @PostMapping("/generate/{orderId}")
    public ResponseEntity<?> generateBill(@PathVariable Long orderId) {
        Optional<Order> optionalOrder = orderRepository.findById(orderId);
        if (optionalOrder.isEmpty()) {
            return ResponseEntity.badRequest().body("Order not found.");
        }

        Order order = optionalOrder.get();

        // Avoid generating duplicate bills
        if (billRepository.existsByOrderId(order.getId())) {
            return ResponseEntity.badRequest().body("Bill already generated for this order.");
        }

        // For demo, fixed total — ideally, calculate from cart/items
        double totalAmount = 500.00;

        Bill bill = new Bill();
        bill.setOrder(order);
        bill.setGeneratedAt(LocalDateTime.now());
        bill.setTotalAmount(totalAmount);

        Bill savedBill = billRepository.save(bill);

        return ResponseEntity.ok(savedBill);
    }

    // Get bill by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getBill(@PathVariable Long id) {
        Optional<Bill> bill = billRepository.findById(id);
        return bill.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Get all bills
    @GetMapping("/all")
    public ResponseEntity<List<Bill>> getAllBills() {
        return ResponseEntity.ok(billRepository.findAll());
    }
}
