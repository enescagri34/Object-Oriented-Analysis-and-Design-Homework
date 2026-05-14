package com.smartlogistics.service.impl;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.order.OrderItem;
import com.smartlogistics.domain.order.OrderStatus;
import com.smartlogistics.domain.product.Product;
import com.smartlogistics.domain.user.User;
import com.smartlogistics.dto.request.CreateOrderItemRequest;
import com.smartlogistics.dto.request.CreateOrderRequest;
import com.smartlogistics.dto.response.OrderItemResponse;
import com.smartlogistics.dto.response.OrderResponse;
import com.smartlogistics.exception.BusinessException;
import com.smartlogistics.exception.NotFoundException;
import com.smartlogistics.repository.OrderRepository;
import com.smartlogistics.repository.ProductRepository;
import com.smartlogistics.repository.UserRepository;
import com.smartlogistics.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {
        User customer = userRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new NotFoundException("Kullanıcı bulunamadı"));

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new BusinessException("Sipariş en az bir ürün içermelidir.");
        }

        Order order = new Order();
        order.setOrderNumber("ORD-" + System.currentTimeMillis());
        order.setCustomer(customer);
        order.setStatus(OrderStatus.PENDING);

        for (CreateOrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new NotFoundException("Ürün bulunamadı: " + itemRequest.getProductId()));

            if (itemRequest.getQuantity() <= 0) {
                throw new BusinessException("Sipariş miktarı pozitif olmalıdır.");
            }

            order.addItem(product, itemRequest.getQuantity());
        }

        order.calculateTotal();
        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sipariş bulunamadı: " + id));
        return mapToResponse(order);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrderByOrderNumber(String orderNumber) {
        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new NotFoundException("Sipariş bulunamadı: " + orderNumber));
        return mapToResponse(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByCustomerId(Long customerId) {
        List<Order> orders = orderRepository.findByCustomerId(customerId);
        return orders.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByStatus(OrderStatus status) {
        List<Order> orders = orderRepository.findByStatus(status);
        return orders.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public OrderResponse approveOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sipariş bulunamadı: " + id));
        order.approve();
        return mapToResponse(orderRepository.save(order));
    }

    @Override
    public OrderResponse startPreparing(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sipariş bulunamadı: " + id));
        order.startPreparing();
        return mapToResponse(orderRepository.save(order));
    }

    @Override
    public OrderResponse shipOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sipariş bulunamadı: " + id));
        order.ship();
        return mapToResponse(orderRepository.save(order));
    }

    @Override
    public OrderResponse deliverOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sipariş bulunamadı: " + id));
        order.deliver();
        return mapToResponse(orderRepository.save(order));
    }

    @Override
    public OrderResponse cancelOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sipariş bulunamadı: " + id));
        order.cancel();
        return mapToResponse(orderRepository.save(order));
    }

    @Override
    public OrderResponse returnOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sipariş bulunamadı: " + id));
        order.returnOrder();
        return mapToResponse(orderRepository.save(order));
    }

    private OrderResponse mapToResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems().stream()
                .map(this::mapToItemResponse)
                .collect(Collectors.toList());

        return OrderResponse.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .customerId(order.getCustomer().getId())
                .customerName(order.getCustomer().getFullName())
                .status(order.getStatus())
                .totalAmount(order.getTotalAmount())
                .items(itemResponses)
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }

    private OrderItemResponse mapToItemResponse(OrderItem item) {
        return OrderItemResponse.builder()
                .productId(item.getProduct().getId())
                .productName(item.getProduct().getName())
                .sku(item.getProduct().getSku())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .lineTotal(item.calculateLineTotal())
                .build();
    }
}
