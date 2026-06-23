package com.example.product.management.product.mapper;

import com.example.product.management.product.dtos.request.ProductRequest;
import com.example.product.management.product.dtos.response.ProductResponse;
import com.example.product.management.product.dtos.transfer.CategoryDTO;
import com.example.product.management.product.entity.Product;

public class ProductMapper {

    public static Product toEntity(ProductRequest request){
        return Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stockQuantity(request.getStockQuantity())
                .categoryId(request.getCategoryId())
                .build();
    }

    public static ProductResponse toResponse(Product entity, CategoryDTO categoryDTO){
        return ProductResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .price(entity.getPrice())
                .stockQuantity(entity.getStockQuantity())
                .categoryDTO(categoryDTO)
                .build();
    }

}
