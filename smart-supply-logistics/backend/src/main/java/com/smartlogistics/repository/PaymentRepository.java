package com.smartlogistics.repository;

import com.smartlogistics.domain.payment.Payment;
import com.smartlogistics.domain.payment.PaymentMethodType;
import com.smartlogistics.domain.payment.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByOrderId(Long orderId);
    List<Payment> findByStatus(PaymentStatus status);
    List<Payment> findByMethodType(PaymentMethodType methodType);
}
