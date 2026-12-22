package com.pluralsight.northwind_traders_springboot.model;

import jakarta.persistence.*;

@Entity // Basically saying this is a table in the SQL database
@Table(name = "sessions") // Specifies the table name, defaults to "Product" if left alone
public class Product {
    @Id // Indicates the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Will assign the next key when prompted to
    private long productId; // Primary key (column 1)
    private String productName; // (column 2)
    private long supplierId; // (column 3)
    private long categoryId; // (column 4)
}
