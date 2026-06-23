package com.example.product.management.category.service;

import com.example.product.management.category.dtos.request.CategoryRequest;
import com.example.product.management.category.dtos.response.CategoryResponse;

import java.util.List;

public interface CategoryInterface {

 public List<CategoryResponse> findAll();
 public CategoryResponse createCategory(CategoryRequest request);
 public CategoryResponse findById(Long id);
 public void deleteCategory(Long id);
}
