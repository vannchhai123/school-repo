package com.vannchhai.school.mapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.vannchhai.school.dto.AddProductRequest;
import com.vannchhai.school.dto.ProductResponse;
import com.vannchhai.school.model.Product;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {
    
    ProductResponse toProductResponse(Product product);

    @Mapping(target = "id", ignore = true)
    Product toProductRequest(AddProductRequest request);
}
