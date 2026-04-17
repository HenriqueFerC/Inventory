package com.henrique.inventory.adapters.out.repository;

import com.henrique.inventory.adapters.out.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProductJpaRepository extends JpaRepository<ProductEntity, Integer> {
    Page<ProductEntity> findAllByProductName(String productName, Pageable pageable);
}
