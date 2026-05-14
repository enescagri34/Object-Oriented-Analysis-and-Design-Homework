package com.smartlogistics.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockResponse {
    private Long id;
    private Long productId;
    private String productName;
    private String sku;
    private int quantity;
    private int minimumStockLevel;
    private boolean belowThreshold;
}
