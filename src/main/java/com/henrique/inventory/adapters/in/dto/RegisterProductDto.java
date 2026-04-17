package com.henrique.inventory.adapters.in.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record RegisterProductDto(
         String productName,
         String description,
         BigDecimal price,
         Integer stock,
         LocalDate expirationDate
) {
}
