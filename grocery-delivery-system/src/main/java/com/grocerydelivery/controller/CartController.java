package com.grocerydelivery.controller;

import com.grocerydelivery.entity.Cart;
import com.grocerydelivery.entity.CartItemRequest;
import com.grocerydelivery.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Cart Controller", description = "Operations related to the shopping cart")
@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Operation(summary = "Add item to cart", description = "Adds an item to a customer's cart by customer ID and item ID.")
    @PostMapping("/add")
    public ResponseEntity<Cart> addItemToCart(@RequestBody CartItemRequest request) {
        return ResponseEntity.ok((Cart) cartService.addItemToCart(request));
    }

    @Operation(summary = "Remove item from cart", description = "Removes an item from a customer's cart.")
    @PostMapping("/remove")
    public ResponseEntity<Cart> removeItemFromCart(@RequestBody CartItemRequest request) {
        return ResponseEntity.ok((Cart) cartService.removeItemFromCart(request));
    }

    @Operation(summary = "View cart", description = "Retrieves the current state of a customer's cart.")
    @GetMapping("/{customerId}")
    public ResponseEntity<Cart> viewCart(@PathVariable Long customerId) {
        return ResponseEntity.ok(cartService.viewCart(customerId));
    }

    @Operation(summary = "Clear cart", description = "Clears all items from a customer's cart.")
    @DeleteMapping("/clear/{customerId}")
    public ResponseEntity<String> clearCart(@PathVariable Long customerId) {
        cartService.clearCart(customerId);
        return ResponseEntity.ok("Cart cleared successfully");
    }
}
