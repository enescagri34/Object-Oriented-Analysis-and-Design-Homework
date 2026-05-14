package com.smartlogistics.dto.response;

import com.smartlogistics.domain.stock.StockMovementType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockMovementResponse {
    private Long id;
    private Long stockId;
    private StockMovementType movementType;
    private int quantity;
    private String description;
    private LocalDateTime createdAt;
}
