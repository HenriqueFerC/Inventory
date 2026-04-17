package com.henrique.inventory.adapters.out;

import com.henrique.inventory.adapters.mapper.IProductMapper;
import com.henrique.inventory.adapters.out.repository.IProductJpaRepository;
import com.henrique.inventory.application.domain.ProductDomain;
import com.henrique.inventory.porters.out.IProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProductRepositoryImpl implements IProductRepository {

    private final IProductJpaRepository productJpaRepository;
    private final IProductMapper productMapper;

    @Override
    public ProductDomain save(ProductDomain productDomain) {
        return productMapper.entityToDomain(
                productJpaRepository.save(
                        productMapper.domainToEntity(productDomain)
                )
        );
    }

    @Override
    public Optional<ProductDomain> findById(Integer id) {
        return productJpaRepository.findById(id)
                .map(productMapper::entityToDomain);
    }

    @Override
    public Page<ProductDomain> findAll(Pageable pageable) {
        return productJpaRepository.findAll(pageable)
                .map(productMapper::entityToDomain);
    }

    @Override
    public Page<ProductDomain> findAllByProductName(String productName, Pageable pageable) {
        return productJpaRepository.findAllByProductName(productName, pageable)
                .map(productMapper::entityToDomain);
    }

    @Override
    public void deleteProduct(Integer id) {
        productJpaRepository.deleteById(id);
    }
}
