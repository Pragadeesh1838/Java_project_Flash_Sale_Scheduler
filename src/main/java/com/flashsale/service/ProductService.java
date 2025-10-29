package com.flashsale.service;

import com.flashsale.model.Product;
import com.flashsale.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    // New method for the product detail page
    public Product getProductById(int id) {
        return productRepository.findById(id).orElse(null);
    }
}