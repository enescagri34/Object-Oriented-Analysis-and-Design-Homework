package com.smartlogistics.service;

import com.smartlogistics.domain.notification.StockSubject;
import com.smartlogistics.domain.product.Product;
import com.smartlogistics.domain.product.SimpleProduct;
import com.smartlogistics.domain.stock.Stock;
import com.smartlogistics.domain.stock.StockMovementType;
import com.smartlogistics.dto.request.CreateInitialStockRequest;
import com.smartlogistics.dto.request.StockUpdateRequest;
import com.smartlogistics.dto.response.StockResponse;
import com.smartlogistics.exception.BusinessException;
import com.smartlogistics.repository.ProductRepository;
import com.smartlogistics.repository.StockMovementRepository;
import com.smartlogistics.repository.StockRepository;
import com.smartlogistics.service.impl.StockServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StockServiceTest {

    @Mock
    private ProductRepository productRepository;
    @Mock
    private StockRepository stockRepository;
    @Mock
    private StockMovementRepository stockMovementRepository;
    @Mock
    private StockSubject stockSubject;

    @InjectMocks
    private StockServiceImpl stockService;

    @Test
    void updateStock_withIncrease_shouldIncreaseQuantity() {
        Product product = SimpleProduct.builder().id(1L).name("Test Product").build();
        Stock stock = Stock.builder().product(product).quantity(100).build();
        StockUpdateRequest request = StockUpdateRequest.builder()
                .productId(1L)
                .quantity(50)
                .movementType(StockMovementType.INCREASE)
                .build();

        when(stockRepository.findByProductId(1L)).thenReturn(Optional.of(stock));
        when(stockRepository.save(any())).thenReturn(stock);

        StockResponse response = stockService.updateStock(request);

        assertEquals(150, response.getQuantity());
        verify(stockRepository).save(stock);
    }

    @Test
    void updateStock_withDecrease_shouldDecreaseQuantity() {
        Product product = SimpleProduct.builder().id(1L).name("Test Product").build();
        Stock stock = Stock.builder().product(product).quantity(100).build();
        StockUpdateRequest request = StockUpdateRequest.builder()
                .productId(1L)
                .quantity(30)
                .movementType(StockMovementType.DECREASE)
                .build();

        when(stockRepository.findByProductId(1L)).thenReturn(Optional.of(stock));
        when(stockRepository.save(any())).thenReturn(stock);

        StockResponse response = stockService.updateStock(request);

        assertEquals(70, response.getQuantity());
        verify(stockRepository).save(stock);
    }

    @Test
    void updateStock_decreaseBelowZero_shouldThrowBusinessException() {
        Product product = SimpleProduct.builder().id(1L).name("Test Product").build();
        Stock stock = Stock.builder().product(product).quantity(20).build();
        StockUpdateRequest request = StockUpdateRequest.builder()
                .productId(1L)
                .quantity(30)
                .movementType(StockMovementType.DECREASE)
                .build();

        when(stockRepository.findByProductId(1L)).thenReturn(Optional.of(stock));

        assertThrows(BusinessException.class, () -> stockService.updateStock(request));
    }

    @Test
    void updateStock_belowThreshold_shouldTriggerStockSubject() {
        Product product = SimpleProduct.builder().id(1L).name("Test Product").minimumStockLevel(50).build();
        Stock stock = Stock.builder().product(product).quantity(60).build();
        StockUpdateRequest request = StockUpdateRequest.builder()
                .productId(1L)
                .quantity(20)
                .movementType(StockMovementType.DECREASE)
                .build();

        when(stockRepository.findByProductId(1L)).thenReturn(Optional.of(stock));
        when(stockRepository.save(any())).thenReturn(stock);

        stockService.updateStock(request);

        verify(stockSubject).notifyObservers(anyString(), anyString());
    }

    @Test
    void createInitialStock_whenStockAlreadyExists_shouldThrowBusinessException() {
        CreateInitialStockRequest request = CreateInitialStockRequest.builder()
                .productId(1L)
                .quantity(100)
                .build();

        when(productRepository.findById(1L)).thenReturn(Optional.of(SimpleProduct.builder().build()));
        when(stockRepository.findByProductId(1L)).thenReturn(Optional.of(new Stock()));

        assertThrows(BusinessException.class, () -> stockService.createInitialStock(request));
    }
}
