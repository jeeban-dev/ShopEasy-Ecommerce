package com.ecommerce.backend.controller;

import com.ecommerce.backend.dto.ApiResponse;
import com.ecommerce.backend.dto.OrderDto;
import com.ecommerce.backend.entity.User;
import com.ecommerce.backend.repository.UserRepository;
import com.ecommerce.backend.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Order operations (placement, history, cancellation).
 * All endpoints require authentication.
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository;

    public OrderController(OrderService orderService, UserRepository userRepository) {
        this.orderService = orderService;
        this.userRepository = userRepository;
    }

    /**
     * POST /api/orders
     * Places a new order from the user's current cart.
     */
    @PostMapping
    public ResponseEntity<ApiResponse<OrderDto.OrderResponse>> placeOrder(
            Authentication authentication,
            @Valid @RequestBody OrderDto.PlaceOrderRequest request) {
        Long userId = getUserId(authentication);
        OrderDto.OrderResponse order = orderService.placeOrder(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(order,"Order placed successfully"));
    }

    /**
     * GET /api/orders
     * Returns the order history for the authenticated user.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderDto.OrderResponse>>> getOrderHistory(
            Authentication authentication) {
        Long userId = getUserId(authentication);
        List<OrderDto.OrderResponse> orders = orderService.getOrderHistory(userId);
        return ResponseEntity.ok(ApiResponse.success(orders,"Order history fetched"));
    }

    /**
     * GET /api/orders/{orderId}
     * Returns a single order by ID (must belong to the authenticated user).
     */
    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse<OrderDto.OrderResponse>> getOrderById(
            Authentication authentication,
            @PathVariable Long orderId) {
        Long userId = getUserId(authentication);
        OrderDto.OrderResponse order = orderService.getOrderById(userId, orderId);
        return ResponseEntity.ok(ApiResponse.success(order,"Order fetched successfully"));
    }

    /**
     * PATCH /api/orders/{orderId}/cancel
     * Cancels an order (only if not yet shipped or delivered).
     */
    @PatchMapping("/{orderId}/cancel")
    public ResponseEntity<ApiResponse<OrderDto.OrderResponse>> cancelOrder(
            Authentication authentication,
            @PathVariable Long orderId) {
        Long userId = getUserId(authentication);
        OrderDto.OrderResponse order = orderService.cancelOrder(userId, orderId);
        return ResponseEntity.ok(ApiResponse.success(order,"Order cancelled successfully"));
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
