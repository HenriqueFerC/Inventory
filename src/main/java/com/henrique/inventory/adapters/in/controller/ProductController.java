package com.henrique.inventory.adapters.in.controller;

import com.henrique.inventory.adapters.in.IProductService;
import com.henrique.inventory.adapters.in.dto.DetailsProductDto;
import com.henrique.inventory.adapters.in.dto.RegisterProductDto;
import com.henrique.inventory.adapters.mapper.IProductMapper;
import com.henrique.inventory.application.service.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    public final IProductService productService;
    public final IProductMapper productMapper;

    @PostMapping
    public ResponseEntity<DetailsProductDto> registerProduct(@RequestBody RegisterProductDto productDto, UriComponentsBuilder uriBuilder) {
        var product = productService.saveProduct(productMapper.dtoToDomain(productDto));
        var uri = uriBuilder.path("/products/{id}").buildAndExpand(product.getId()).toUri();
        return ResponseEntity.created(uri).body(productMapper.domainToDto(product));
    }
}
