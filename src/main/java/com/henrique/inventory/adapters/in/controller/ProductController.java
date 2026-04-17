package com.henrique.inventory.adapters.in.controller;

import com.henrique.inventory.adapters.in.IProductService;
import com.henrique.inventory.adapters.in.dto.DetailsProductDto;
import com.henrique.inventory.adapters.in.dto.RegisterProductDto;
import com.henrique.inventory.adapters.mapper.IProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    public final IProductService productService;
    public final IProductMapper productMapper;

    @PostMapping("/register")
    public ResponseEntity<DetailsProductDto> registerProduct(@RequestBody RegisterProductDto productDto, UriComponentsBuilder uriBuilder) {
        var product = productService.saveProduct(productMapper.dtoToDomain(productDto));
        var uri = uriBuilder.path("/products/{id}").buildAndExpand(product.getId()).toUri();
        return ResponseEntity.created(uri).body(productMapper.domainToDto(product));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetailsProductDto> getProductById(@PathVariable Integer id) {
        var product = productService.getProductById(id);
        return ResponseEntity.ok(productMapper.domainToDto(product));
    }

    @GetMapping("/search")
    public ResponseEntity<List<DetailsProductDto>> getAllProducts(Pageable pageable) {
        var list = productService.getAllProducts(pageable).stream().map(productMapper::domainToDto).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<DetailsProductDto>> getAllProductsByName(@RequestParam String productName, Pageable pageable) {
        var list = productService.getAllProductsByName(productName ,pageable).map(productMapper::domainToDto);
        return ResponseEntity.ok(list);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<DetailsProductDto> updateProduct(@PathVariable("id") Integer id, @RequestBody RegisterProductDto productDto) {
        var updatedProduct = productService.updateProduct(id, productMapper.dtoToDomain(productDto));
        return ResponseEntity.ok(productMapper.domainToDto(updatedProduct));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Integer id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
