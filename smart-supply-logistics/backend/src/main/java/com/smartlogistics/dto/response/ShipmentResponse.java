package com.smartlogistics.dto.response;

import com.smartlogistics.domain.shipping.CargoCompanyType;
import com.smartlogistics.domain.shipping.ShipmentStatus;
import com.smartlogistics.domain.shipping.ShippingExtraServiceType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentResponse {
    private Long id;
    private Long orderId;
    private String orderNumber;
    private CargoCompanyType cargoCompanyType;
    private String trackingNumber;
    private double distanceKm;
    private double weightKg;
    private BigDecimal basePrice;
    private BigDecimal finalPrice;
    private ShipmentStatus status;
    private Set<ShippingExtraServiceType> extraServices;
    private LocalDateTime createdAt;
}
