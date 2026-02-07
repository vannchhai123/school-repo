package com.vannchhai.school.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vannchhai.school.dto.AddProductRequest;
import com.vannchhai.school.dto.ProductResponse;
import com.vannchhai.school.dto.UpdateProductRequest;
import com.vannchhai.school.model.Product;
import com.vannchhai.school.service.ProductService;

@RestController
@RequestMapping(ProductController.ROOT_URL)
public class ProductController {
    public static final String ROOT_URL = "/v2/api/products";

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProduct() {
        return productService.getAll();
    }

    @PostMapping
    public ProductResponse createProduct(@RequestBody AddProductRequest request) {
        return productService.addProduct(request);
    }

    @GetMapping("/{id}")
    public ProductResponse getProductDetail(@PathVariable Long id){
        return productService.getSingleProduct(id);
    }

    @PatchMapping("/{id}")
    public ProductResponse updateProduct(@PathVariable Long id, @RequestBody UpdateProductRequest request) {
        return productService.updateProduct(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
