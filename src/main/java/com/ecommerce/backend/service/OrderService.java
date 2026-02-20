package com.ecommerce.backend.service;


import java.util.List;

import com.ecommerce.backend.dto.OrderDto;

/**
 * Service interface for Order operations.
 */
public interface OrderService {
    OrderDto.OrderResponse placeOrder(Long userId, OrderDto.PlaceOrderRequest request);
    OrderDto.OrderResponse getOrderById(Long userId, Long orderId);
    List<OrderDto.OrderResponse> getOrderHistory(Long userId);
    OrderDto.OrderResponse cancelOrder(Long userId, Long orderId);
}
