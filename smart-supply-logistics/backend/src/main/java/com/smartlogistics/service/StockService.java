package com.smartlogistics.service;

import com.smartlogistics.dto.request.CreateInitialStockRequest;
import com.smartlogistics.dto.request.StockUpdateRequest;
import com.smartlogistics.dto.response.StockMovementResponse;
import com.smartlogistics.dto.response.StockResponse;

import java.util.List;

public interface StockService {
    StockResponse createInitialStock(CreateInitialStockRequest request);
    StockResponse updateStock(StockUpdateRequest request);
    StockResponse getStockByProductId(Long productId);
    List<StockMovementResponse> getStockMovements(Long stockId);
}
