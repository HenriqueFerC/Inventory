package com.henrique.inventory.application.service;

import com.henrique.inventory.adapters.in.IProductService;
import com.henrique.inventory.application.domain.ProductDomain;
import com.henrique.inventory.exceptions.BadCredentialsException;
import com.henrique.inventory.exceptions.ResourceNotFoundException;
import com.henrique.inventory.porters.out.IProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class ProductServiceImpl implements IProductService {

    private final IProductRepository productRepository;

    public ProductServiceImpl(IProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductDomain saveProduct(ProductDomain productDomain) {
        return productRepository.save(productDomain);
    }

    @Override
    public ProductDomain getProductById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!"));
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
        existingProduct.updateProduct(productDomain);
        return productRepository.save(existingProduct);
    }

    @Override
    public void deleteProduct(Integer id) {
        getProductById(id);
        productRepository.deleteProduct(id);
    }

}
