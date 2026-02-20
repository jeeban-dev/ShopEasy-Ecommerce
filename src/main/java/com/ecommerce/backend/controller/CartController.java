package com.ecommerce.backend.controller;

import com.ecommerce.backend.dto.ApiResponse;
import com.ecommerce.backend.dto.CartDto;
import com.ecommerce.backend.entity.User;
import com.ecommerce.backend.repository.UserRepository;
import com.ecommerce.backend.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for shopping cart operations.
 * All endpoints require authentication.
 */
@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;
    private final UserRepository userRepository;

    public CartController(CartService cartService, UserRepository userRepository) {
        this.cartService = cartService;
        this.userRepository = userRepository;
    }

    /**
     * GET /api/cart
     * Returns the current user's cart.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<CartDto.CartResponse>> getCart(Authentication authentication) {
        Long userId = getUserId(authentication);
        CartDto.CartResponse cart = cartService.getCartByUserId(userId);
        return ResponseEntity.ok(ApiResponse.success(cart,"Cart fetched successfully"));
    }

    /**
     * POST /api/cart/items
     * Adds a product to the cart (or increments quantity if already present).
     */
    @PostMapping("/items")
    public ResponseEntity<ApiResponse<CartDto.CartResponse>> addToCart(
            Authentication authentication,
            @Valid @RequestBody CartDto.AddToCartRequest request) {
        Long userId = getUserId(authentication);
        CartDto.CartResponse cart = cartService.addToCart(userId, request);
        return ResponseEntity.ok(ApiResponse.success(cart,"Item added to cart"));
    }

    /**
     * PUT /api/cart/items/{itemId}
     * Updates the quantity of a cart item.
     */
    @PutMapping("/items/{itemId}")
    public ResponseEntity<ApiResponse<CartDto.CartResponse>> updateCartItem(
            Authentication authentication,
            @PathVariable Long itemId,
            @Valid @RequestBody CartDto.UpdateCartItemRequest request) {
        Long userId = getUserId(authentication);
        CartDto.CartResponse cart = cartService.updateCartItem(userId, itemId, request);
        return ResponseEntity.ok(ApiResponse.success(cart,"Cart item updated"));
    }

    /**
     * DELETE /api/cart/items/{itemId}
     * Removes an item from the cart.
     */
    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<ApiResponse<CartDto.CartResponse>> removeFromCart(
            Authentication authentication,
            @PathVariable Long itemId) {
        Long userId = getUserId(authentication);
        CartDto.CartResponse cart = cartService.removeFromCart(userId, itemId);
        return ResponseEntity.ok(ApiResponse.success(cart,"Item removed from cart"));
    }

    /**
     * DELETE /api/cart
     * Clears all items from the cart.
     */
    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> clearCart(Authentication authentication) {
        Long userId = getUserId(authentication);
        cartService.clearCart(userId);
        return ResponseEntity.ok(ApiResponse.success(null,"Cart cleared"));
    }

    /**
     * Resolves the user ID from the JWT authentication context.
     */
    private Long getUserId(Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getId();
    }
}
