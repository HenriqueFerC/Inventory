package com.henrique.inventory.adapters.out;

import com.henrique.inventory.adapters.out.mapper.IProductMapper;
import com.henrique.inventory.adapters.out.repository.IProductJpaRepository;
import com.henrique.inventory.application.domain.ProductDomain;
import com.henrique.inventory.exceptions.BadCredentialsException;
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
    private final IProductMapper productMapper;

    @Override
    public ProductDomain save(ProductDomain productDomain) {
        return productMapper.toDomain(
                productJpaRepository.save(
                        productMapper.toEntity(productDomain)
                )
        );
    }

    @Override
    public Optional<ProductDomain> findById(Integer id) {
        return productJpaRepository.findById(id)
                .map(productMapper::toDomain);
    }

    @Override
    public Page<ProductDomain> findAll(Pageable pageable) {
        return productJpaRepository.findAll(pageable)
                .map(productMapper::toDomain);
    }

    @Override
    public Page<ProductDomain> findAllByProductName(String productName, Pageable pageable) {
        return productJpaRepository.findAllByProductName(productName, pageable)
                .map(productMapper::toDomain);
    }
}
