package com.henrique.inventory.application.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ProductDomain {

    private Integer id;
    private String productName;
    private String description;
    private BigDecimal price;
    private LocalDate expirationDate;

    public void updateProduct(ProductDomain productDomain) {
        this.productName = productDomain.getProductName();
        this.description = productDomain.getDescription();
        this.price = productDomain.getPrice();
        this.expirationDate = productDomain.getExpirationDate();
    }

    public void retail(Integer quantity) {
        if(quantity >= 3) {
            this.price = this.price.multiply(new BigDecimal("0.90"));
        }
    }

    public ProductDomain() {
    }

    public ProductDomain(Integer id, String productName, String description, BigDecimal price, LocalDate expirationDate) {
        this.id = id;
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.expirationDate = expirationDate;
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
        this.price = price;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }
}
