package com.ecommerce.backend.service;

import com.ecommerce.backend.dto.CartDto;

/**
 * Service interface for Cart operations.
 */
public interface CartService {
    CartDto.CartResponse getCartByUserId(Long userId);
    CartDto.CartResponse addToCart(Long userId, CartDto.AddToCartRequest request);
    CartDto.CartResponse updateCartItem(Long userId, Long cartItemId, CartDto.UpdateCartItemRequest request);
    CartDto.CartResponse removeFromCart(Long userId, Long cartItemId);
    void clearCart(Long userId);
}

