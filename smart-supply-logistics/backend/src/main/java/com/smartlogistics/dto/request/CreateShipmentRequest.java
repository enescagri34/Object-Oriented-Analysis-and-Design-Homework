package com.smartlogistics.dto.request;

import com.smartlogistics.domain.shipping.CargoCompanyType;
import com.smartlogistics.domain.shipping.ShippingExtraServiceType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateShipmentRequest {
    @NotNull(message = "Order ID cannot be null")
    private Long orderId;

    @NotNull(message = "Cargo company type cannot be null")
    private CargoCompanyType cargoCompanyType;

    @DecimalMin(value = "0.1", message = "Weight must be at least 0.1 kg")
    private double weightKg;

    @DecimalMin(value = "0.1", message = "Distance must be at least 0.1 km")
    private double distanceKm;

    private Set<ShippingExtraServiceType> extraServices;
}
