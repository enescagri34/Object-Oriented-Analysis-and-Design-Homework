package com.smartlogistics.domain.order.state;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.order.OrderStatus;
import com.smartlogistics.exception.BusinessException;

public class PendingState implements OrderState {

    @Override
    public void approve(Order order) {
        order.changeStatus(OrderStatus.APPROVED);
    }

    @Override
    public void startPreparing(Order order) {
        throw new BusinessException("Sipariş onaylanmadan hazırlanmaya başlanamaz.");
    }

    @Override
    public void ship(Order order) {
        throw new BusinessException("Bekleyen sipariş kargolanamaz.");
    }

    @Override
    public void deliver(Order order) {
        throw new BusinessException("Bekleyen sipariş teslim edilemez.");
    }

    @Override
    public void cancel(Order order) {
        order.changeStatus(OrderStatus.CANCELLED);
    }

    @Override
    public void returnOrder(Order order) {
        throw new BusinessException("Bekleyen sipariş iade edilemez.");
    }
}
