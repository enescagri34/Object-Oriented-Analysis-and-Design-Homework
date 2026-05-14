package com.smartlogistics.domain.order.state;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.order.OrderStatus;
import com.smartlogistics.exception.BusinessException;

public class PreparingState implements OrderState {

    @Override
    public void approve(Order order) {
        throw new BusinessException("Hazırlanan sipariş zaten onaylanmıştır.");
    }

    @Override
    public void startPreparing(Order order) {
        throw new BusinessException("Sipariş zaten hazırlanıyor.");
    }

    @Override
    public void ship(Order order) {
        order.changeStatus(OrderStatus.SHIPPED);
    }

    @Override
    public void deliver(Order order) {
        throw new BusinessException("Kargolanmamış sipariş teslim edilemez.");
    }

    @Override
    public void cancel(Order order) {
        throw new BusinessException("Hazırlanan sipariş iptal edilemez.");
    }

    @Override
    public void returnOrder(Order order) {
        throw new BusinessException("Kargolanmamış sipariş iade edilemez.");
    }
}
