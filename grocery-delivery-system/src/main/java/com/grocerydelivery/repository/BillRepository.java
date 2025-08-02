package com.grocerydelivery.repository;

import com.grocerydelivery.entity.Bill;
import com.grocerydelivery.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {

    // Find bill by associated order
    Optional<Bill> findByOrder(Order order);

    // Optional: get latest bill for a user by userId
    Optional<Bill> findTopByOrder_UserIdOrderByCreatedAtDesc(Long userId);

    boolean existsByOrderId(Long id);
}

