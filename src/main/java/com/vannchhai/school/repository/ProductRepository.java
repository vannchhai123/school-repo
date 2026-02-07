package com.vannchhai.school.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.vannchhai.school.model.Product;

@Repository
public class ProductRepository {
    
    public static final List<Product> products = new ArrayList<>();

    private long count = 3L;

    static {
        products.add(new Product(1L, "Laptop", "High-end gaming laptop", "BrandX", 1200.0));
        products.add(new Product(2L, "Smartphone", "Latest OLED screen phone", "BrandY", 800.0));
        products.add(new Product(3L, "Headphones", "Noise cancelling wireless", "BrandZ", 250.0));
    }

    public List<Product> findAll() {
        return products;
    }

    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }

    public Product save(Product product){
        count++;
        product.setId(count);
        products.add(product);
        return product;
    }

    public void deleteById(Long id){
        products.removeIf(product -> product.getId().equals(id));
    }

    public void update(Long id, Product updateProduct) {
        findById(id).ifPresent(p -> {
            p.setName(updateProduct.getName());
            p.setDescription(updateProduct.getDescription());
            p.setBrand(updateProduct.getBrand());
            p.setPrice(updateProduct.getPrice());
        });
    }
}
