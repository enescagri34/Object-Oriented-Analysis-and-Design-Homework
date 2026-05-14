package com.smartlogistics.domain.shipping;

import com.smartlogistics.domain.order.Order;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "shipments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CargoCompanyType cargoCompanyType;

    @Column(unique = true)
    private String trackingNumber;

    @Column(nullable = false)
    private double distanceKm;

    @Column(nullable = false)
    private double weightKg;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal basePrice;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal finalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ShipmentStatus status = ShipmentStatus.PREPARING;

    @ElementCollection(targetClass = ShippingExtraServiceType.class)
    @CollectionTable(name = "shipment_extra_services", joinColumns = @JoinColumn(name = "shipment_id"))
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Set<ShippingExtraServiceType> extraServices = new HashSet<>();

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) {
            status = ShipmentStatus.PREPARING;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public void markShipped() {
        this.status = ShipmentStatus.SHIPPED;
    }

    public void markDelivered() {
        this.status = ShipmentStatus.DELIVERED;
    }

    public void markReturned() {
        this.status = ShipmentStatus.RETURNED;
    }
}
