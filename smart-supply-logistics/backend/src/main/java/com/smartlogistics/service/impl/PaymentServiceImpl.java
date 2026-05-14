package com.smartlogistics.service.impl;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.payment.Payment;
import com.smartlogistics.domain.payment.PaymentResult;
import com.smartlogistics.domain.payment.PaymentStatus;
import com.smartlogistics.domain.payment.strategy.PaymentStrategy;
import com.smartlogistics.domain.payment.strategy.PaymentStrategyProvider;
import com.smartlogistics.dto.request.PaymentRequest;
import com.smartlogistics.dto.response.PaymentResponse;
import com.smartlogistics.exception.BusinessException;
import com.smartlogistics.exception.NotFoundException;
import com.smartlogistics.repository.OrderRepository;
import com.smartlogistics.repository.PaymentRepository;
import com.smartlogistics.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final PaymentStrategyProvider strategyProvider;

    @Override
    public PaymentResponse pay(PaymentRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new NotFoundException("Sipariş bulunamadı: " + request.getOrderId()));

        Optional<Payment> existingPayment = paymentRepository.findByOrderId(order.getId());
        if (existingPayment.isPresent() && existingPayment.get().getStatus() == PaymentStatus.COMPLETED) {
            throw new BusinessException("Bu sipariş için zaten tamamlanmış bir ödeme mevcut.");
        }

        PaymentStrategy strategy = strategyProvider.getStrategy(request.getMethodType());
        PaymentResult result = strategy.pay(order, request);

        Payment payment = existingPayment.orElseGet(Payment::new);
        payment.setOrder(order);
        payment.setAmount(order.getTotalAmount());
        payment.setMethodType(request.getMethodType());

        if (result.isSuccess()) {
            payment.markCompleted(result.getTransactionReference());
            order.approve();
        } else {
            payment.markFailed();
        }

        Payment savedPayment = paymentRepository.save(payment);
        orderRepository.save(order);

        return mapToResponse(savedPayment);
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentResponse getPaymentByOrderId(Long orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new NotFoundException("Siparişe ait ödeme bulunamadı: " + orderId));
        return mapToResponse(payment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentResponse> getPaymentsByStatus(PaymentStatus status) {
        return paymentRepository.findByStatus(status).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PaymentResponse refundPayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new NotFoundException("Ödeme bulunamadı: " + paymentId));
        
        payment.refund();
        Payment savedPayment = paymentRepository.save(payment);
        return mapToResponse(savedPayment);
    }

    private PaymentResponse mapToResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .orderId(payment.getOrder().getId())
                .orderNumber(payment.getOrder().getOrderNumber())
                .amount(payment.getAmount())
                .methodType(payment.getMethodType())
                .status(payment.getStatus())
                .transactionReference(payment.getTransactionReference())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}
