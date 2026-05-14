package com.smartlogistics.service;

import com.smartlogistics.dto.request.CreateProductRequest;
import com.smartlogistics.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(CreateProductRequest request);
    List<ProductResponse> getAllActiveProducts();
    ProductResponse getProductById(Long id);
}
