package com.henrique.inventory.application.service;

import com.henrique.inventory.adapters.in.IProductService;
import com.henrique.inventory.application.domain.ProductDomain;
import com.henrique.inventory.exceptions.BadCredentialsException;
import com.henrique.inventory.porters.out.IProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ProductServiceImpl implements IProductService {

    private final IProductRepository productRepository;

    public ProductServiceImpl(IProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductDomain saveProduct(ProductDomain productDomain) {
        if(productDomain.getPrice().compareTo(new BigDecimal("0.00")) < 0) {
            throw new BadCredentialsException("Price cannot be negative");
        }
        return productRepository.save(productDomain);
    }

    @Override
    public ProductDomain getProductById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new BadCredentialsException("Product not found!"));
    }

    @Override
    public Page<ProductDomain> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Override
    public Page<ProductDomain>  getAllProductsByName(String productName,Pageable pageable) {
        return productRepository.findAllByProductName(productName, pageable);
    }

    @Override
    public ProductDomain updateProduct(Integer id, ProductDomain productDomain) {
        ProductDomain existingProduct = getProductById(id);
        if(productDomain.getPrice().compareTo(new BigDecimal("0.00")) < 0) {
            throw new BadCredentialsException("Price cannot be negative");
        }
        existingProduct.updateProduct(productDomain);
        return productRepository.save(existingProduct);
    }

}
