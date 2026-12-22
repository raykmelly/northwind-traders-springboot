package com.pluralsight.northwind_traders_springboot.model;

import jakarta.persistence.*;

@Entity // This java class maps to an SQL table
@Table(name = "products") // Specifies the table name, defaults to "Product" if left alone
public class Product {
    @Id // Indicates the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Will assign the next key when prompted to
    private Long productId; // Primary key (column 1)
    private String productName; // (column 2)
    private Long supplierId; // (column 3)
    private Long categoryId; // (column 4)
}
