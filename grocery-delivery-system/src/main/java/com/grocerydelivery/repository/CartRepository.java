package com.grocerydelivery.repository;

import com.grocerydelivery.entity.Cart;
import com.grocerydelivery.entity.Item;
import com.grocerydelivery.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    @Query("SELECT ci.item FROM CartItem ci WHERE ci.cart.user.id = :userId")
    List<Item> findItemsByUserId(@Param("userId") Long userId);

    Optional<Cart> findByUser(User user);

    void deleteByUser(User user);

    Optional<Cart> findByUser_Username(String username); // Fix for proper entity mapping
}
