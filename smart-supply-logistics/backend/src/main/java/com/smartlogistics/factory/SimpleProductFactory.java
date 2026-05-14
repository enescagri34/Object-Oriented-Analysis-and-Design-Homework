package com.smartlogistics.factory;

import com.smartlogistics.domain.product.Product;
import com.smartlogistics.domain.product.SimpleProduct;
import com.smartlogistics.dto.request.CreateProductRequest;
import org.springframework.stereotype.Component;

/**
 * TASARIM DESENİ: Factory Method (Somut Fabrika)
 * 
 * Amaç: Basit ürünlerin (SimpleProduct) nesne üretim mantığını kapsülleyerek, 
 * ProductFactory arayüzünü uygular. Bu sayede üst seviye sınıflar somut 
 * sınıflara bağımlı kalmaz.
 */
@Component
public class SimpleProductFactory implements ProductFactory {

    @Override
    public Product createProduct(CreateProductRequest request) {
        return SimpleProduct.builder()
                .name(request.getName())
                .sku(request.getSku())
                .description(request.getDescription())
                .category(request.getCategory())
                .price(request.getPrice())
                .minimumStockLevel(request.getMinimumStockLevel())
                .active(true)
                .build();
    }
}
