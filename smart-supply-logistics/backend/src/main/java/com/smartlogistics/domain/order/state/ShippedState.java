package com.smartlogistics.domain.order.state;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.order.OrderStatus;
import com.smartlogistics.exception.BusinessException;

public class ShippedState implements OrderState {

    @Override
    public void approve(Order order) {
        throw new BusinessException("Kargolanmış sipariş onaylanamaz.");
    }

    @Override
    public void startPreparing(Order order) {
        throw new BusinessException("Kargolanmış sipariş hazırlanamaz.");
    }

    @Override
    public void ship(Order order) {
        throw new BusinessException("Sipariş zaten kargolandı.");
    }

    @Override
    public void deliver(Order order) {
        order.changeStatus(OrderStatus.DELIVERED);
    }

    @Override
    public void cancel(Order order) {
        throw new BusinessException("Kargodaki sipariş iptal edilemez, yalnızca iade edilebilir.");
    }

    @Override
    public void returnOrder(Order order) {
        order.changeStatus(OrderStatus.RETURNED);
    }
}
