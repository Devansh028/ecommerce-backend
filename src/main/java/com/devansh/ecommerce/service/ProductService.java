package com.devansh.ecommerce.service;


import com.devansh.ecommerce.exception.ProductNotFoundException;
import com.devansh.ecommerce.model.Product;
import com.devansh.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() ->
                new ProductNotFoundException("Product not found with id: " + id));
    }

    public void deleteProductById(Long id) {
        productRepository.deleteById(id);
    }

}
