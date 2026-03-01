package com.ecommerce.store.service;

import com.ecommerce.store.model.Product;
import com.ecommerce.store.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() { return productRepository.findAll(); }
    public List<Product> getByCategory(String cat) { return productRepository.findByCategory(cat); }
    public List<Product> getFeatured() { return productRepository.findTop8ByOrderByIdDesc(); }
    public Product getById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }
    public Product save(Product product) { return productRepository.save(product); }
    public void delete(Long id) { productRepository.deleteById(id); }
}

