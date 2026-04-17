package com.henrique.inventory.adapters.mapper;

import com.henrique.inventory.adapters.in.dto.DetailsProductDto;
import com.henrique.inventory.adapters.in.dto.RegisterProductDto;
import com.henrique.inventory.adapters.out.entity.ProductEntity;
import com.henrique.inventory.application.domain.ProductDomain;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IProductMapper {

    ProductEntity domainToEntity(ProductDomain product);

    ProductDomain entityToDomain(ProductEntity product);

    ProductDomain dtoToDomain(RegisterProductDto registerProductDto);

    DetailsProductDto domainToDto(ProductDomain productDomain);
}
