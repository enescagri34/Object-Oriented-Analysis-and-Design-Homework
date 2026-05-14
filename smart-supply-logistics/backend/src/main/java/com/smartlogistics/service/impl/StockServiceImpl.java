package com.smartlogistics.service.impl;

import com.smartlogistics.domain.product.Product;
import com.smartlogistics.domain.stock.Stock;
import com.smartlogistics.domain.stock.StockMovement;
import com.smartlogistics.domain.stock.StockMovementType;
import com.smartlogistics.dto.request.CreateInitialStockRequest;
import com.smartlogistics.dto.request.StockUpdateRequest;
import com.smartlogistics.dto.response.StockMovementResponse;
import com.smartlogistics.dto.response.StockResponse;
import com.smartlogistics.exception.BusinessException;
import com.smartlogistics.exception.NotFoundException;
import com.smartlogistics.repository.ProductRepository;
import com.smartlogistics.repository.StockMovementRepository;
import com.smartlogistics.repository.StockRepository;
import com.smartlogistics.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

    private final ProductRepository productRepository;
    private final StockRepository stockRepository;
    private final StockMovementRepository stockMovementRepository;
    private final com.smartlogistics.domain.notification.StockSubject stockSubject;

    @Override
    @Transactional
    public StockResponse createInitialStock(CreateInitialStockRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new NotFoundException("Ürün bulunamadı. ID: " + request.getProductId()));

        if (stockRepository.findByProductId(request.getProductId()).isPresent()) {
            throw new BusinessException("Bu ürün için zaten stok kaydı mevcut.");
        }

        if (request.getQuantity() < 0) {
            throw new BusinessException("Stok miktarı negatif olamaz.");
        }

        Stock stock = Stock.builder()
                .product(product)
                .quantity(request.getQuantity())
                .build();

        stock = stockRepository.save(stock);

        if (request.getQuantity() > 0) {
            StockMovement movement = StockMovement.builder()
                    .stock(stock)
                    .movementType(StockMovementType.INCREASE)
                    .quantity(request.getQuantity())
                    .description("İlk stok girişi")
                    .build();
            stockMovementRepository.save(movement);
        }

        return mapToStockResponse(stock);
    }

    @Override
    @Transactional
    public StockResponse updateStock(StockUpdateRequest request) {
        Stock stock = stockRepository.findByProductId(request.getProductId())
                .orElseThrow(() -> new NotFoundException("Ürüne ait stok kaydı bulunamadı. Ürün ID: " + request.getProductId()));

        switch (request.getMovementType()) {
            case INCREASE:
            case RETURN:
                stock.increase(request.getQuantity());
                break;
            case DECREASE:
                stock.decrease(request.getQuantity());
                break;
            case ADJUSTMENT:
                if (request.getQuantity() < 0) {
                    throw new BusinessException("ADJUSTMENT işleminde miktar negatif olamaz.");
                }
                stock.setQuantity(request.getQuantity());
                break;
        }

        StockMovement movement = StockMovement.builder()
                .stock(stock)
                .movementType(request.getMovementType())
                .quantity(request.getQuantity())
                .description(request.getDescription())
                .build();

        stockMovementRepository.save(movement);
        stock = stockRepository.save(stock);

        if (stock.isBelowThreshold()) {
            String title = "Stok Eşik Uyarısı";
            String message = stock.getProduct().getName() + " ürünü minimum stok seviyesinin altına düştü.";
            stockSubject.notifyObservers(title, message);
        }

        return mapToStockResponse(stock);
    }

    @Override
    @Transactional(readOnly = true)
    public StockResponse getStockByProductId(Long productId) {
        Stock stock = stockRepository.findByProductId(productId)
                .orElseThrow(() -> new NotFoundException("Ürüne ait stok kaydı bulunamadı. Ürün ID: " + productId));
        return mapToStockResponse(stock);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StockMovementResponse> getStockMovements(Long stockId) {
        return stockMovementRepository.findByStockId(stockId).stream()
                .map(this::mapToStockMovementResponse)
                .collect(Collectors.toList());
    }

    private StockResponse mapToStockResponse(Stock stock) {
        return StockResponse.builder()
                .id(stock.getId())
                .productId(stock.getProduct().getId())
                .productName(stock.getProduct().getName())
                .sku(stock.getProduct().getSku())
                .quantity(stock.getQuantity())
                .minimumStockLevel(stock.getProduct().getMinimumStockLevel())
                .belowThreshold(stock.isBelowThreshold())
                .build();
    }

    private StockMovementResponse mapToStockMovementResponse(StockMovement movement) {
        return StockMovementResponse.builder()
                .id(movement.getId())
                .stockId(movement.getStock().getId())
                .movementType(movement.getMovementType())
                .quantity(movement.getQuantity())
                .description(movement.getDescription())
                .createdAt(movement.getCreatedAt())
                .build();
    }
}
