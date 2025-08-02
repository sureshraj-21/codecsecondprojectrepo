package com.grocerydelivery.repository;

import com.grocerydelivery.entity.Item;
import com.grocerydelivery.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    /**
     * Get all distinct items ordered by a specific user ID.
     */
    @Query("SELECT DISTINCT i FROM Order o JOIN o.items i WHERE o.user.id = :userId")
    Set<Item> findItemsByUserId(@Param("userId") Long userId);

    /**
     * Find all orders placed by a user using their user ID.
     */
    List<Order> findByUserId(Long userId);

    /**
     * Find all orders for a given status (case-insensitive).
     */
    List<Order> findByStatusIgnoreCase(String status);

    /**
     * Find all orders for a specific user by their username.
     */
    List<Order> findByUser_Username(String username);

    /**
     * Find orders for a specific user and status.
     */
    List<Order> findByUserIdAndStatus(Long userId, String status);
}
