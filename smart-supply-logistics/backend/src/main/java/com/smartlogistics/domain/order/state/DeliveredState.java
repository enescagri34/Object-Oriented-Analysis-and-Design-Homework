package com.smartlogistics.domain.order.state;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.exception.BusinessException;

public class DeliveredState implements OrderState {

    private void throwError() {
        throw new BusinessException("Teslim edilmiş sipariş üzerinde işlem yapılamaz.");
    }

    @Override
    public void approve(Order order) { throwError(); }

    @Override
    public void startPreparing(Order order) { throwError(); }

    @Override
    public void ship(Order order) { throwError(); }

    @Override
    public void deliver(Order order) { throwError(); }

    @Override
    public void cancel(Order order) { throwError(); }

    @Override
    public void returnOrder(Order order) { throwError(); }
}
