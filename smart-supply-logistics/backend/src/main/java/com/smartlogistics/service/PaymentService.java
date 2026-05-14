package com.smartlogistics.service;

import com.smartlogistics.domain.payment.PaymentStatus;
import com.smartlogistics.dto.request.PaymentRequest;
import com.smartlogistics.dto.response.PaymentResponse;

import java.util.List;

public interface PaymentService {
    PaymentResponse pay(PaymentRequest request);
    PaymentResponse getPaymentByOrderId(Long orderId);
    List<PaymentResponse> getPaymentsByStatus(PaymentStatus status);
    PaymentResponse refundPayment(Long paymentId);
}
