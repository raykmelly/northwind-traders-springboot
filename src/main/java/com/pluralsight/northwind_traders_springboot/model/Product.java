package com.pluralsight.northwind_traders_springboot.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity // This java class maps to an SQL table
@Table(name = "products") // Specifies the table name, defaults to "Product" if left alone
public class Product {
    @Id // Indicates the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Will assign the next key when prompted to
    @Column(name = "ProductID") // The name of the column in SQL
    private Long productId;

    @Column(name = "ProductName")
    private String productName;

    @Column(name = "CategoryId")
    private Long categoryId;

    @Column(name = "UnitPrice")
    private BigDecimal unitPrice;

    // Getters & setters
    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
}
