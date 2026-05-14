package com.smartlogistics.domain.order;

import com.smartlogistics.domain.order.state.*;
import com.smartlogistics.exception.BusinessException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderStateTest {

    private Order order;

    @BeforeEach
    void setUp() {
        order = Order.builder()
                .orderNumber("ORD-001")
                .status(OrderStatus.PENDING)
                .build();
    }

    @Test
    void pendingOrder_approve_shouldBecomeApproved() {
        order.approve();
        assertEquals(OrderStatus.APPROVED, order.getStatus());
    }

    @Test
    void approvedOrder_startPreparing_shouldBecomePreparing() {
        order.setStatus(OrderStatus.APPROVED);
        order.startPreparing();
        assertEquals(OrderStatus.PREPARING, order.getStatus());
    }

    @Test
    void preparingOrder_ship_shouldBecomeShipped() {
        order.setStatus(OrderStatus.PREPARING);
        order.ship();
        assertEquals(OrderStatus.SHIPPED, order.getStatus());
    }

    @Test
    void shippedOrder_deliver_shouldBecomeDelivered() {
        order.setStatus(OrderStatus.SHIPPED);
        order.deliver();
        assertEquals(OrderStatus.DELIVERED, order.getStatus());
    }

    @Test
    void shippedOrder_cancel_shouldThrowBusinessException() {
        order.setStatus(OrderStatus.SHIPPED);
        assertThrows(BusinessException.class, () -> order.cancel());
    }

    @Test
    void deliveredOrder_cancel_shouldThrowBusinessException() {
        order.setStatus(OrderStatus.DELIVERED);
        assertThrows(BusinessException.class, () -> order.cancel());
    }
}
