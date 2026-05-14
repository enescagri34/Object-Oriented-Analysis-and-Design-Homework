package com.smartlogistics.service;

import com.smartlogistics.domain.shipping.ShipmentStatus;
import com.smartlogistics.dto.request.CreateShipmentRequest;
import com.smartlogistics.dto.response.ShipmentResponse;

import java.util.List;

public interface ShipmentService {
    ShipmentResponse createShipment(CreateShipmentRequest request);
    ShipmentResponse getShipmentByOrderId(Long orderId);
    ShipmentResponse getShipmentByTrackingNumber(String trackingNumber);
    List<ShipmentResponse> getShipmentsByStatus(ShipmentStatus status);
    ShipmentResponse markDelivered(Long shipmentId);
    ShipmentResponse markReturned(Long shipmentId);
}
