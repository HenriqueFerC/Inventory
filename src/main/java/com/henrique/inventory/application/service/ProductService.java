package com.henrique.inventory.application.service;

import com.henrique.inventory.application.domain.ProductDomain;
import com.henrique.inventory.exceptions.BadCredentialsException;
import com.henrique.inventory.porters.out.IProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final IProductRepository productRepository;

    public ProductService(IProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductDomain saveProduct(ProductDomain productDomain) {
        if(productDomain.getPrice().compareTo(new BigDecimal("0.00")) < 0) {
            throw new BadCredentialsException("Price cannot be negative");
        }
        return productRepository.save(productDomain);
    }

    public ProductDomain getProductById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new BadCredentialsException("Product not found!"));
    }

    public List<ProductDomain> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public Page<ProductDomain>  getAllProductsByName(String productName,Pageable pageable) {
        return productRepository.findAllByProductName(productName, pageable);
    }

    public ProductDomain updateProduct(Integer id, ProductDomain productDomain) {
        ProductDomain existingProduct = getProductById(id);
        if(productDomain.getPrice().compareTo(new BigDecimal("0.00")) < 0) {
            throw new BadCredentialsException("Price cannot be negative");
        }
        existingProduct.updateProduct(productDomain);
        return productRepository.save(existingProduct);
    }

}
