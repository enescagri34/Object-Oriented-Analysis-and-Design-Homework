package com.smartlogistics.facade;

import com.smartlogistics.domain.payment.PaymentStatus;
import com.smartlogistics.domain.stock.StockMovementType;
import com.smartlogistics.dto.request.CreateOrderAndPayRequest;
import com.smartlogistics.dto.request.CreateOrderItemRequest;
import com.smartlogistics.dto.request.CreateOrderRequest;
import com.smartlogistics.dto.request.PaymentRequest;
import com.smartlogistics.dto.request.StockUpdateRequest;
import com.smartlogistics.dto.response.OrderProcessResponse;
import com.smartlogistics.dto.response.OrderResponse;
import com.smartlogistics.dto.response.PaymentResponse;
import com.smartlogistics.infrastructure.logging.AuditLogger;
import com.smartlogistics.service.OrderService;
import com.smartlogistics.service.PaymentService;
import com.smartlogistics.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * TASARIM DESENİ: Facade
 * 
 * Amaç: İstemci tarafındaki karmaşıklığı azaltmak için birden fazla alt 
 * servisi (Order, Payment, Stock, Audit) tek bir basitleştirilmiş arayüz 
 * arkasında toplar. Bu sayede istemci, karmaşık iş akışlarını bilmek 
 * zorunda kalmadan tek bir metot çağrısı ile işlemi yürütebilir.
 */
@Service
@RequiredArgsConstructor
public class OrderProcessFacade {

    private final OrderService orderService;
    private final PaymentService paymentService;
    private final StockService stockService;
    private final AuditLogger auditLogger;

    @Transactional
    public OrderProcessResponse createOrderAndPay(CreateOrderAndPayRequest request) {
        // 1. Sipariş oluştur
        CreateOrderRequest createOrderRequest = CreateOrderRequest.builder()
                .customerId(request.getCustomerId())
                .items(request.getItems())
                .build();
        
        OrderResponse orderResponse = orderService.createOrder(createOrderRequest);
        auditLogger.log("ORDER_CREATED", "Sipariş oluşturuldu: " + orderResponse.getOrderNumber());

        // 2. Ödeme yap
        PaymentRequest paymentRequest = PaymentRequest.builder()
                .orderId(orderResponse.getId())
                .methodType(request.getPaymentMethodType())
                .build();
        
        PaymentResponse paymentResponse = paymentService.pay(paymentRequest);

        // 3. Ödeme başarılıysa stok düş
        String message = "";
        if (paymentResponse.getStatus() == PaymentStatus.COMPLETED) {
            auditLogger.log("PAYMENT_COMPLETED", "Ödeme başarılı: " + paymentResponse.getTransactionReference());
            
            for (CreateOrderItemRequest item : request.getItems()) {
                StockUpdateRequest stockUpdateRequest = StockUpdateRequest.builder()
                        .productId(item.getProductId())
                        .quantity(item.getQuantity())
                        .movementType(StockMovementType.DECREASE)
                        .description("Sipariş nedeniyle stok düşüldü: " + orderResponse.getOrderNumber())
                        .build();
                stockService.updateStock(stockUpdateRequest);
            }
            auditLogger.log("STOCK_DECREASED", "Sipariş için stok düşüldü: " + orderResponse.getOrderNumber());
            message = "Sipariş başarıyla oluşturuldu, ödeme alındı ve stoklar güncellendi.";
        } else {
            auditLogger.log("PAYMENT_FAILED", "Ödeme başarısız: " + orderResponse.getOrderNumber());
            message = "Sipariş oluşturuldu fakat ödeme başarısız oldu.";
        }

        // 4. Güncel sipariş durumunu çek ve response döndür
        OrderResponse updatedOrder = orderService.getOrderById(orderResponse.getId());
        return OrderProcessResponse.builder()
                .order(updatedOrder)
                .payment(paymentResponse)
                .message(message)
                .build();
    }
}
