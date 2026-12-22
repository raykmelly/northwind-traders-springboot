package com.pluralsight.northwind_traders_springboot.service;

import com.pluralsight.northwind_traders_springboot.model.Product;
import com.pluralsight.northwind_traders_springboot.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Tells spring to manage this service as a "bean"
public class ProductService {
    // Repository
    private final ProductRepository productRepository;

    // Constructor
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Returns all the products in the database
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Returns the product by id (if empty then you handle the logic)
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Updates existing product
    public Optional<Product> updateProduct(Long id, Product product) {
        // 1. No such row? Return an empty box
        if (!productRepository.existsById(id)) {
            return Optional.empty();
        }

        // 2. Stamp the ID from the URL onto the new data
        product.setProductId(id);

        // 3. Save (updates, because that ID exists), then box the result
        return Optional.of(productRepository.save(product));
    }

    // Create a new product
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // Deletes an existing product
    public void deleteProduct(Long productId) {
        productRepository.deleteById(productId);
    }

}
