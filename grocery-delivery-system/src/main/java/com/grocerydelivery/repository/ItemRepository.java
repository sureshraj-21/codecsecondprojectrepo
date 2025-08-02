package com.grocerydelivery.repository;

import com.grocerydelivery.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    // Find items by category but exclude a specific item by ID
    @Query("SELECT i FROM Item i WHERE i.category = :category AND i.id <> :excludeItemId")
    List<Item> findRelatedItems(@Param("category") String category, @Param("excludeItemId") Long excludeItemId);

    // Get the top 10 items ordered by purchase count (assumes purchaseCount exists)
    List<Item> findTop10ByOrderByPurchaseCountDesc();

    // Get the top 10 items ordered by price
    List<Item> findTop10ByOrderByPriceDesc();

    // Find items by name, case-insensitive search
    List<Item> findByNameContainingIgnoreCase(String name);

    // Find items that are in stock (quantity > 0)
    List<Item> findByQuantityInStockGreaterThan(int quantity);

    // Find items by category, case-insensitive
    List<Item> findByCategoryIgnoreCase(String category);

    // Find items with stock less than a given threshold
    List<Item> findByStockLessThan(int threshold);
}
