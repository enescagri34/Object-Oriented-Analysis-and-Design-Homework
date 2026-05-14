package com.smartlogistics.domain.order;

import com.smartlogistics.domain.order.state.*;
import com.smartlogistics.domain.product.Product;
import com.smartlogistics.domain.user.User;
import com.smartlogistics.exception.BusinessException;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "orderNumber")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String orderNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();

    @Column(nullable = false, precision = 19, scale = 2)
    @Builder.Default
    private BigDecimal totalAmount = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private OrderStatus status = OrderStatus.PENDING;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) {
            status = OrderStatus.PENDING;
        }
        if (totalAmount == null) {
            totalAmount = BigDecimal.ZERO;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public void addItem(Product product, int quantity) {
        if (product == null) {
            throw new BusinessException("Siparişe eklenecek ürün boş olamaz.");
        }
        if (quantity <= 0) {
            throw new BusinessException("Sipariş miktarı pozitif olmalıdır.");
        }

        if (this.items == null) {
            this.items = new ArrayList<>();
        }

        OrderItem item = OrderItem.builder()
                .order(this)
                .product(product)
                .quantity(quantity)
                .unitPrice(product.calculatePrice())
                .build();

        this.items.add(item);
        calculateTotal();
    }

    public void calculateTotal() {
        if (this.items == null || this.items.isEmpty()) {
            this.totalAmount = BigDecimal.ZERO;
            return;
        }

        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : this.items) {
            total = total.add(item.calculateLineTotal());
        }
        this.totalAmount = total;
    }

    private OrderState getState() {
        if (status == null) {
            return new PendingState();
        }
        switch (status) {
            case PENDING: return new PendingState();
            case APPROVED: return new ApprovedState();
            case PREPARING: return new PreparingState();
            case SHIPPED: return new ShippedState();
            case DELIVERED: return new DeliveredState();
            case CANCELLED: return new CancelledState();
            case RETURNED: return new ReturnedState();
            default: return new PendingState();
        }
    }

    public void changeStatus(OrderStatus newStatus) {
        this.status = newStatus;
    }

    public void approve() {
        getState().approve(this);
    }

    public void startPreparing() {
        getState().startPreparing(this);
    }

    public void ship() {
        getState().ship(this);
    }

    public void deliver() {
        getState().deliver(this);
    }

    public void cancel() {
        getState().cancel(this);
    }

    public void returnOrder() {
        getState().returnOrder(this);
    }
}
