package com.smartlogistics.dto.request;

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
public class CreateInitialStockRequest {

    @NotNull(message = "Ürün ID boş olamaz")
    private Long productId;

    @Min(value = 0, message = "Başlangıç stok miktarı negatif olamaz")
    private int quantity;
}
