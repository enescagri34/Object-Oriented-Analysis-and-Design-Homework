package com.smartlogistics.factory;

import com.smartlogistics.domain.product.ProductType;
import com.smartlogistics.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.Map;

@Component
public class ProductFactoryProvider {

    private final Map<ProductType, ProductFactory> factories;

    public ProductFactoryProvider(SimpleProductFactory simpleProductFactory,
                                  CompositeProductFactory compositeProductFactory) {
        this.factories = new EnumMap<>(ProductType.class);
        this.factories.put(ProductType.SIMPLE, simpleProductFactory);
        this.factories.put(ProductType.COMPOSITE, compositeProductFactory);
    }

    public ProductFactory getFactory(ProductType productType) {
        if (productType == null) {
            throw new BusinessException("Ürün tipi boş olamaz.");
        }

        ProductFactory factory = factories.get(productType);
        if (factory == null) {
            throw new BusinessException("Desteklenmeyen ürün tipi: " + productType);
        }

        return factory;
    }
}
