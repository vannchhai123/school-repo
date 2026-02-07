package com.vannchhai.school.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.vannchhai.school.dto.AddProductRequest;
import com.vannchhai.school.dto.ProductResponse;
import com.vannchhai.school.dto.UpdateProductRequest;
import com.vannchhai.school.mapper.ProductMapper;
import com.vannchhai.school.model.Product;
import com.vannchhai.school.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    public ProductResponse addProduct(AddProductRequest request) {
        Product product = productMapper.toProductRequest(request);
        Product savedProduct = productRepository.save(product);
        return productMapper.toProductResponse(savedProduct);
    }

    @Override
    public ProductResponse getSingleProduct(Long id) {
       Optional<Product> product = productRepository.findById(id);
        if(product.isEmpty()) {
            return null;
        }
        return productMapper.toProductResponse(product.get());
    }

    @Override
    public ProductResponse updateProduct(Long id, UpdateProductRequest request) {
        Optional<Product> products = productRepository.findById(id);
        if(products.isEmpty()) {
            return null;
        }

        Product product = products.get();
        product.setName(request.getName());
        
        Product savProduct = productRepository.save(product);
        return productMapper.toProductResponse(savProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    
}
