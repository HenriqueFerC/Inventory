package com.henrique.inventory.adapters.out.mapper;

import com.henrique.inventory.adapters.out.entity.ProductEntity;
import com.henrique.inventory.application.domain.ProductDomain;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IProductMapper {

    ProductEntity toEntity(ProductDomain product);

    ProductDomain toDomain(ProductEntity product);
}
