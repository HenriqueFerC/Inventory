package com.henrique.inventory.adapters.in;

import com.henrique.inventory.application.domain.ProductDomain;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IProductService {
    ProductDomain saveProduct(ProductDomain productDomain);
    ProductDomain getProductById(Integer id);
    Page<ProductDomain> getAllProducts(Pageable pageable);
    Page<ProductDomain>  getAllProductsByName(String productName,Pageable pageable);
    ProductDomain updateProduct(Integer id, ProductDomain productDomain);
    void deleteProduct(Integer id);
}
