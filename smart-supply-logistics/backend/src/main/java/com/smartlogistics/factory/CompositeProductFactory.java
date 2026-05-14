package com.smartlogistics.factory;

import com.smartlogistics.domain.product.CompositeProduct;
import com.smartlogistics.domain.product.Product;
import com.smartlogistics.dto.request.CreateProductRequest;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

/**
 * TASARIM DESENİ: Factory Method (Somut Fabrika)
 * 
 * Amaç: Bileşik/Karmaşık ürünlerin (CompositeProduct) ve bunlara bağlı 
 * bileşenlerin (ProductComponent) üretim mantığını kapsüller. 
 */
@Component
public class CompositeProductFactory implements ProductFactory {

    @Override
    public Product createProduct(CreateProductRequest request) {
        return CompositeProduct.builder()
                .name(request.getName())
                .sku(request.getSku())
                .description(request.getDescription())
                .category(request.getCategory())
                .price(request.getPrice())
                .minimumStockLevel(request.getMinimumStockLevel())
                .active(true)
                .components(new ArrayList<>())
                .build();
    }
}
