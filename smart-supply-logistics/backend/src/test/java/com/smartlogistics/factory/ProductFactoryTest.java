package com.smartlogistics.factory;

import com.smartlogistics.domain.product.CompositeProduct;
import com.smartlogistics.domain.product.Product;
import com.smartlogistics.domain.product.ProductType;
import com.smartlogistics.domain.product.SimpleProduct;
import com.smartlogistics.dto.request.CreateProductRequest;
import com.smartlogistics.exception.BusinessException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProductFactoryTest {

    private ProductFactoryProvider provider;
    private SimpleProductFactory simpleProductFactory;
    private CompositeProductFactory compositeProductFactory;

    @BeforeEach
    void setUp() {
        simpleProductFactory = new SimpleProductFactory();
        compositeProductFactory = new CompositeProductFactory();
        provider = new ProductFactoryProvider(simpleProductFactory, compositeProductFactory);
    }

    @Test
    void createSimpleProduct_shouldReturnSimpleProduct() {
        CreateProductRequest request = CreateProductRequest.builder()
                .name("Mouse")
                .sku("M-001")
                .price(BigDecimal.valueOf(50))
                .productType(ProductType.SIMPLE)
                .build();

        ProductFactory factory = provider.getFactory(ProductType.SIMPLE);
        Product product = factory.createProduct(request);

        assertTrue(product instanceof SimpleProduct);
        assertEquals("Mouse", product.getName());
        assertEquals("M-001", product.getSku());
    }

    @Test
    void createCompositeProduct_shouldReturnCompositeProduct() {
        CreateProductRequest request = CreateProductRequest.builder()
                .name("Bilgisayar")
                .sku("PC-001")
                .price(BigDecimal.valueOf(1500))
                .productType(ProductType.COMPOSITE)
                .build();

        ProductFactory factory = provider.getFactory(ProductType.COMPOSITE);
        Product product = factory.createProduct(request);

        assertTrue(product instanceof CompositeProduct);
        assertEquals("Bilgisayar", product.getName());
        assertEquals("PC-001", product.getSku());
    }

    @Test
    void getFactory_withUnsupportedType_shouldThrowBusinessException() {
        assertThrows(BusinessException.class, () -> provider.getFactory(null));
    }
}
