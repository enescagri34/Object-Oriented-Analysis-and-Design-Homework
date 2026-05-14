package com.smartlogistics.dto.request;

import com.smartlogistics.domain.stock.StockMovementType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockUpdateRequest {

    @NotNull(message = "Ürün ID boş olamaz")
    private Long productId;

    @Min(value = 1, message = "Stok hareket miktarı 1'den küçük olamaz")
    private int quantity;

    @NotNull(message = "Stok hareket tipi boş olamaz")
    private StockMovementType movementType;

    private String description;
}
