package com.henrique.inventory.porters.out;

import com.henrique.inventory.application.domain.ProductDomain;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface IProductRepository {
    ProductDomain save(ProductDomain productDomain);
    Optional<ProductDomain> findById(Integer id);
    List<ProductDomain> findAll(Pageable pageable);
    Page<ProductDomain> findAllByProductName(String productName, Pageable pageable);
}
