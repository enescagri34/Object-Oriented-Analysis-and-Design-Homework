package com.smartlogistics.service;

import com.smartlogistics.domain.order.OrderStatus;
import com.smartlogistics.dto.request.CreateOrderRequest;
import com.smartlogistics.dto.response.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(CreateOrderRequest request);
    OrderResponse getOrderById(Long id);
    OrderResponse getOrderByOrderNumber(String orderNumber);
    List<OrderResponse> getOrdersByCustomerId(Long customerId);
    List<OrderResponse> getOrdersByStatus(OrderStatus status);
    OrderResponse approveOrder(Long id);
    OrderResponse startPreparing(Long id);
    OrderResponse shipOrder(Long id);
    OrderResponse deliverOrder(Long id);
    OrderResponse cancelOrder(Long id);
    OrderResponse returnOrder(Long id);
}
