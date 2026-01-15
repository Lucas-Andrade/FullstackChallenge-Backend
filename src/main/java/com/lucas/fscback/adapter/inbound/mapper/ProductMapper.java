package com.lucas.fscback.adapter.inbound.mapper;

import com.lucas.fscback.adapter.inbound.dto.ProductDto;
import com.lucas.fscback.domain.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    // 1. Convert Entity to DTO
    @Mapping(source = "mainImage", target = "image")
    ProductDto toDto(Product product);

    // 2. Convert DTO to Entity
    @Mapping(source = "image", target = "mainImage")
    Product toEntity(ProductDto productDto);

}
