package com.example.product.management.category.mapper;

import com.example.product.management.category.dtos.request.CategoryRequest;
import com.example.product.management.category.dtos.response.CategoryResponse;
import com.example.product.management.category.entity.Category;

public class CategoryMapper {

    public static Category toEntity(CategoryResponse categoryResponse){
       if(categoryResponse == null){
           return null;
       }

       return Category.builder()
               .id(categoryResponse.getId())
               .name(categoryResponse.getName())
               .description(categoryResponse.getDescription())
               .build();
    }

    public static Category toEntity(CategoryRequest categoryRequest){
        if(categoryRequest == null){
            return null;
        }

        return Category.builder()
                .name(categoryRequest.getName())
                .description(categoryRequest.getDescription())
                .build();
    }

    public static CategoryResponse toResponse(Category entity){
        if(entity == null){
            return null;
        }

        return CategoryResponse.builder()
                .name(entity.getName())
                .id(entity.getId())
                .description(entity.getDescription())
                .build();
    }
}
