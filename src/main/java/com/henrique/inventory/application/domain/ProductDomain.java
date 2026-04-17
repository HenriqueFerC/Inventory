package com.henrique.inventory.application.domain;

import com.henrique.inventory.exceptions.BadCredentialsException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ProductDomain {

    private Integer id;
    private String productName;
    private String description;
    private BigDecimal price;
    private Integer stock;
    private LocalDate expirationDate;

    public void updateProduct(ProductDomain productDomain) {
        this.productName = productDomain.getProductName();
        this.description = productDomain.getDescription();
        this.price = productDomain.getPrice();
        this.stock = productDomain.stock;
        this.expirationDate = productDomain.getExpirationDate();
    }

    public void retail(Integer quantity) {
        if(quantity >= 3) {
            this.price = this.price.multiply(new BigDecimal("0.90"));
        }
    }

    public ProductDomain() {
    }

    public ProductDomain(Integer id, String productName, String description, BigDecimal price, LocalDate expirationDate, Integer stock) {
        this.id = id;
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.expirationDate = expirationDate;
        this.stock = stock;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        if(price.compareTo(new BigDecimal("0.00")) <= 0) {
            throw new BadCredentialsException("Price should be positive!");
        }
        this.price = price;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        if(expirationDate.isBefore(LocalDate.now())) {
            throw new BadCredentialsException("Expiration date should be in the future!");
        }
        this.expirationDate = expirationDate;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        if(stock <= 0) {
            throw new BadCredentialsException("Stock should be positive!");
        }
        this.stock = stock;
    }
}
