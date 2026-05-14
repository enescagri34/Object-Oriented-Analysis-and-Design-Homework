package com.smartlogistics.domain.order.state;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.order.OrderStatus;
import com.smartlogistics.exception.BusinessException;

public class ApprovedState implements OrderState {

    @Override
    public void approve(Order order) {
        throw new BusinessException("Sipariş zaten onaylanmış.");
    }

    @Override
    public void startPreparing(Order order) {
        order.changeStatus(OrderStatus.PREPARING);
    }

    @Override
    public void ship(Order order) {
        throw new BusinessException("Hazırlanmayan sipariş kargolanamaz.");
    }

    @Override
    public void deliver(Order order) {
        throw new BusinessException("Onaylanmış sipariş doğrudan teslim edilemez.");
    }

    @Override
    public void cancel(Order order) {
        order.changeStatus(OrderStatus.CANCELLED);
    }

    @Override
    public void returnOrder(Order order) {
        throw new BusinessException("Kargolanmamış sipariş iade edilemez.");
    }
}
