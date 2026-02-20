package com.ecommerce.backend.mapper;

import com.ecommerce.backend.dto.OrderDto;
import com.ecommerce.backend.entity.Order;
import com.ecommerce.backend.entity.OrderItem;

import java.util.List;
import java.util.stream.Collectors;

public class OrderMapper {

    public static OrderDto.OrderResponse toResponse(Order order) {

        if (order == null) {
            return null;
        }

        List<OrderDto.OrderItemResponse> items = order.getOrderItems()
                .stream()
                .map(OrderMapper::toOrderItemResponse)
                .collect(Collectors.toList());

        OrderDto.OrderResponse response = new OrderDto.OrderResponse();
        response.setId(order.getId());
        response.setUserId(order.getUser() != null ? order.getUser().getId() : null);
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus() != null ? order.getStatus().name() : null);
        response.setShippingAddress(order.getShippingAddress());
        response.setPaymentMethod(order.getPaymentMethod());
        response.setOrderItems(items);
        response.setCreatedAt(order.getCreatedAt());
        response.setUpdatedAt(order.getUpdatedAt());

        return response;
    }

    private static OrderDto.OrderItemResponse toOrderItemResponse(OrderItem orderItem) {

        OrderDto.OrderItemResponse itemResponse = new OrderDto.OrderItemResponse();

        itemResponse.setProductId(
                orderItem.getProduct() != null ? orderItem.getProduct().getId() : null
        );

        itemResponse.setProductName(
                orderItem.getProduct() != null ? orderItem.getProduct().getName() : null
        );

        itemResponse.setProductImageUrl(
                orderItem.getProduct() != null ? orderItem.getProduct().getImageUrl() : null
        );

        itemResponse.setQuantity(orderItem.getQuantity());
        itemResponse.setUnitPrice(orderItem.getUnitPrice());
        itemResponse.setSubTotal(orderItem.getSubtotal());

        return itemResponse;
    }
}
