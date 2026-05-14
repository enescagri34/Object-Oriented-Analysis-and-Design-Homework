package com.smartlogistics.service.impl;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.order.OrderStatus;
import com.smartlogistics.domain.shipping.Shipment;
import com.smartlogistics.domain.shipping.ShipmentStatus;
import com.smartlogistics.domain.shipping.ShippingExtraServiceType;
import com.smartlogistics.domain.shipping.adapter.CargoAdapter;
import com.smartlogistics.domain.shipping.adapter.CargoAdapterProvider;
import com.smartlogistics.domain.shipping.decorator.BaseShippingCost;
import com.smartlogistics.domain.shipping.decorator.FragileItemDecorator;
import com.smartlogistics.domain.shipping.decorator.InsuredShippingDecorator;
import com.smartlogistics.domain.shipping.decorator.ShippingCost;
import com.smartlogistics.dto.request.CreateShipmentRequest;
import com.smartlogistics.dto.response.ShipmentResponse;
import com.smartlogistics.exception.BusinessException;
import com.smartlogistics.exception.NotFoundException;
import com.smartlogistics.repository.OrderRepository;
import com.smartlogistics.repository.ShipmentRepository;
import com.smartlogistics.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final OrderRepository orderRepository;
    private final CargoAdapterProvider cargoAdapterProvider;

    @Override
    public ShipmentResponse createShipment(CreateShipmentRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new NotFoundException("Sipariş bulunamadı: " + request.getOrderId()));

        Optional<Shipment> existingShipment = shipmentRepository.findByOrderId(order.getId());
        if (existingShipment.isPresent()) {
            throw new BusinessException("Bu sipariş için zaten bir kargo oluşturulmuş.");
        }

        if (order.getStatus() != OrderStatus.PREPARING) {
            throw new BusinessException("Kargo yalnızca hazırlanıyor (PREPARING) durumundaki sipariş için oluşturulabilir.");
        }

        CargoAdapter adapter = cargoAdapterProvider.getAdapter(request.getCargoCompanyType());
        String trackingNumber = adapter.generateTrackingNumber(order);
        BigDecimal basePrice = adapter.calculateBasePrice(request.getWeightKg(), request.getDistanceKm());

        ShippingCost cost = new BaseShippingCost(basePrice);

        if (request.getExtraServices() != null) {
            if (request.getExtraServices().contains(ShippingExtraServiceType.INSURANCE)) {
                cost = new InsuredShippingDecorator(cost);
            }
            if (request.getExtraServices().contains(ShippingExtraServiceType.FRAGILE_PROTECTION)) {
                cost = new FragileItemDecorator(cost);
            }
        }

        BigDecimal finalPrice = cost.calculate();

        Shipment shipment = Shipment.builder()
                .order(order)
                .cargoCompanyType(request.getCargoCompanyType())
                .trackingNumber(trackingNumber)
                .weightKg(request.getWeightKg())
                .distanceKm(request.getDistanceKm())
                .basePrice(basePrice)
                .finalPrice(finalPrice)
                .extraServices(request.getExtraServices())
                .status(ShipmentStatus.PREPARING)
                .build();

        Shipment savedShipment = shipmentRepository.save(shipment);

        order.ship();
        orderRepository.save(order);

        return mapToResponse(savedShipment);
    }

    @Override
    @Transactional(readOnly = true)
    public ShipmentResponse getShipmentByOrderId(Long orderId) {
        Shipment shipment = shipmentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new NotFoundException("Siparişe ait kargo bulunamadı: " + orderId));
        return mapToResponse(shipment);
    }

    @Override
    @Transactional(readOnly = true)
    public ShipmentResponse getShipmentByTrackingNumber(String trackingNumber) {
        Shipment shipment = shipmentRepository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new NotFoundException("Kargo takip numarası bulunamadı: " + trackingNumber));
        return mapToResponse(shipment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ShipmentResponse> getShipmentsByStatus(ShipmentStatus status) {
        return shipmentRepository.findByStatus(status).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ShipmentResponse markDelivered(Long shipmentId) {
        Shipment shipment = shipmentRepository.findById(shipmentId)
                .orElseThrow(() -> new NotFoundException("Kargo bulunamadı: " + shipmentId));
        
        shipment.markDelivered();
        shipment.getOrder().deliver();
        
        orderRepository.save(shipment.getOrder());
        Shipment savedShipment = shipmentRepository.save(shipment);
        
        return mapToResponse(savedShipment);
    }

    @Override
    public ShipmentResponse markReturned(Long shipmentId) {
        Shipment shipment = shipmentRepository.findById(shipmentId)
                .orElseThrow(() -> new NotFoundException("Kargo bulunamadı: " + shipmentId));

        shipment.markReturned();
        shipment.getOrder().returnOrder();
        
        orderRepository.save(shipment.getOrder());
        Shipment savedShipment = shipmentRepository.save(shipment);

        return mapToResponse(savedShipment);
    }

    private ShipmentResponse mapToResponse(Shipment shipment) {
        return ShipmentResponse.builder()
                .id(shipment.getId())
                .orderId(shipment.getOrder().getId())
                .orderNumber(shipment.getOrder().getOrderNumber())
                .cargoCompanyType(shipment.getCargoCompanyType())
                .trackingNumber(shipment.getTrackingNumber())
                .distanceKm(shipment.getDistanceKm())
                .weightKg(shipment.getWeightKg())
                .basePrice(shipment.getBasePrice())
                .finalPrice(shipment.getFinalPrice())
                .status(shipment.getStatus())
                .extraServices(shipment.getExtraServices())
                .createdAt(shipment.getCreatedAt())
                .build();
    }
}
