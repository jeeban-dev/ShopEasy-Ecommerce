package com.ecommerce.backend.mapper;

import com.ecommerce.backend.dto.CartDto;
import com.ecommerce.backend.entity.Cart;
import com.ecommerce.backend.entity.CartItem;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class CartMapper {

    // ========================
    // Entity → Response DTO
    // ========================
    public static CartDto.CartResponse toResponse(Cart cart) {

        if (cart == null) {
            return null;
        }

        List<CartDto.CartItemResponse> items = cart.getCartItems()
                .stream()
                .map(CartMapper::toCartItemResponse)
                .collect(Collectors.toList());

        BigDecimal totalAmount = items.stream()
                .map(CartDto.CartItemResponse::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int totalItems = items.stream()
                .mapToInt(CartDto.CartItemResponse::getQuantity)
                .sum();

        CartDto.CartResponse response = new CartDto.CartResponse();
        response.setCartId(cart.getId());
        response.setItems(items);
        response.setTotalAmount(totalAmount);
        response.setTotalItems(totalItems);

        return response;
    }

    private static CartDto.CartItemResponse toCartItemResponse(CartItem cartItem) {

        BigDecimal subTotal = cartItem.getUnitPrice()
                .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

        CartDto.CartItemResponse item = new CartDto.CartItemResponse();
        item.setCartItemId(cartItem.getId());
        item.setProductId(cartItem.getProduct().getId());
        item.setProductName(cartItem.getProduct().getName());
        item.setProductImageUrl(cartItem.getProduct().getImageUrl());
        item.setQuantity(cartItem.getQuantity());
        item.setUnitPrice(cartItem.getUnitPrice());
        item.setSubtotal(subTotal);

        return item;
    }
}
