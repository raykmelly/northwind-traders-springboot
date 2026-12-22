package com.pluralsight.northwind_traders_springboot.repository;

import com.pluralsight.northwind_traders_springboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// Says this interface is a repository for SQL. It handles all the Java -> SQL code.
// Allows you to save, find, update or delete data from the database
@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    // Searches products by name, returns a list of the product objects
    List<Product> findByProductName(String name);

    // Searches product's with text found inside the name
    List<Product> findByProductNameContainingIgnoreCase(String name);

    // Searches for product by categoryId
    Optional<Product> findByCategoryId(Long id);
}
