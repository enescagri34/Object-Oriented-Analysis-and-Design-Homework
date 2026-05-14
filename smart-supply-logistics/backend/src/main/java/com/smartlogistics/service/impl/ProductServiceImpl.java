package com.smartlogistics.service.impl;

import com.smartlogistics.domain.product.CompositeProduct;
import com.smartlogistics.domain.product.Product;
import com.smartlogistics.domain.product.SimpleProduct;
import com.smartlogistics.dto.request.CreateProductRequest;
import com.smartlogistics.dto.response.ProductResponse;
import com.smartlogistics.exception.BusinessException;
import com.smartlogistics.exception.NotFoundException;
import com.smartlogistics.factory.ProductFactory;
import com.smartlogistics.factory.ProductFactoryProvider;
import com.smartlogistics.repository.ProductRepository;
import com.smartlogistics.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductFactoryProvider productFactoryProvider;

    @Override
    @Transactional
    public ProductResponse createProduct(CreateProductRequest request) {
        if (productRepository.existsBySku(request.getSku())) {
            throw new BusinessException("Bu SKU koduna sahip bir ürün zaten mevcut: " + request.getSku());
        }

        ProductFactory factory = productFactoryProvider.getFactory(request.getProductType());
        Product product = factory.createProduct(request);

        product = productRepository.save(product);

        return mapToResponse(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllActiveProducts() {
        List<Product> activeProducts = productRepository.findByActiveTrue();
        return activeProducts.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ürün bulunamadı. ID: " + id));
        return mapToResponse(product);
    }

    private ProductResponse mapToResponse(Product product) {
        String productType = "UNKNOWN";
        if (product instanceof SimpleProduct) {
            productType = "SIMPLE";
        } else if (product instanceof CompositeProduct) {
            productType = "COMPOSITE";
        }

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .sku(product.getSku())
                .description(product.getDescription())
                .category(product.getCategory())
                .price(product.getPrice())
                .minimumStockLevel(product.getMinimumStockLevel())
                .active(product.isActive())
                .productType(productType)
                .build();
    }
}
