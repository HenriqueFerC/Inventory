package com.henrique.inventory.adapters.in.dto;

import com.henrique.inventory.application.domain.ProductDomain;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DetailsProductDto(Integer id,String productName, String description, BigDecimal price, Integer stock, LocalDate expirationDate) {
    public DetailsProductDto(ProductDomain productDomain) {
        this(productDomain.getId(), productDomain.getProductName(), productDomain.getDescription(), productDomain.getPrice(), productDomain.getStock(), productDomain.getExpirationDate());
    }
}
