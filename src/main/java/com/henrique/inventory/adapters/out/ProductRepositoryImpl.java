package com.henrique.inventory.adapters.out;

import com.henrique.inventory.adapters.out.entity.ProductEntity;
import com.henrique.inventory.adapters.out.repository.IProductJpaRepository;
import com.henrique.inventory.application.domain.ProductDomain;
import com.henrique.inventory.porters.out.IProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductRepositoryImpl implements IProductRepository {

    private final IProductJpaRepository productJpaRepository;

    @Override
    public ProductDomain save(ProductDomain productDomain) {
        ProductEntity productEntity = new ProductEntity(productDomain);
    }

    @Override
    public Optional<ProductDomain> findById(Integer id) {
        return Optional.empty();
    }

    @Override
    public List<ProductDomain> findAll(Pageable pageable) {
        return List.of();
    }

    @Override
    public Page<ProductDomain> findAllByProductName(String productName, Pageable pageable) {
        return null;
    }
}
