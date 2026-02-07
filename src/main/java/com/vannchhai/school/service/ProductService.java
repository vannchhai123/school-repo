package com.vannchhai.school.service;

import java.util.List;

import com.vannchhai.school.dto.AddProductRequest;
import com.vannchhai.school.dto.ProductResponse;
import com.vannchhai.school.dto.UpdateProductRequest;
import com.vannchhai.school.model.Product;

public interface ProductService {
    List<Product> getAll();
    ProductResponse addProduct(AddProductRequest request);
    ProductResponse getSingleProduct(Long id);
    ProductResponse updateProduct(Long id, UpdateProductRequest request);
    void deleteProduct(Long id);
}
