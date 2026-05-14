package com.smartlogistics.dto.request;

import com.smartlogistics.domain.product.ProductType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProductRequest {

    @NotBlank(message = "Ürün adı boş olamaz")
    private String name;

    @NotBlank(message = "SKU boş olamaz")
    private String sku;

    private String description;

    private String category;

    @NotNull(message = "Fiyat boş olamaz")
    @DecimalMin(value = "0.01", message = "Fiyat 0.01'den küçük olamaz")
    private BigDecimal price;

    @Min(value = 0, message = "Minimum stok seviyesi negatif olamaz")
    private int minimumStockLevel;

    @NotNull(message = "Ürün tipi boş olamaz")
    private ProductType productType;
}
