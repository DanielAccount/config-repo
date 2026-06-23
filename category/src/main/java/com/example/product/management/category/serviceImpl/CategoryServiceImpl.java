package com.example.product.management.category.serviceImpl;

import com.example.product.management.category.dtos.request.CategoryRequest;
import com.example.product.management.category.dtos.response.CategoryResponse;
import com.example.product.management.category.entity.Category;
import com.example.product.management.category.mapper.CategoryMapper;
import com.example.product.management.category.repository.CategoryRepository;
import com.example.product.management.category.service.CategoryInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryInterface {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<CategoryResponse> findAll() {

        return categoryRepository.findAll()
                .stream()
                .map(CategoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {

        Category categoryEntity = CategoryMapper.toEntity(request);
        Category savedCategory = categoryRepository.save(categoryEntity);

        return CategoryMapper.toResponse(savedCategory);
    }

    @Override
    public CategoryResponse findById(Long id) {

        return categoryRepository.findById(id)
                .map(CategoryMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Category not found with such id"));
    }

    @Override
    public void deleteCategory(Long id) {
       if(!categoryRepository.existsById(id)){
           throw new RuntimeException("Cannot delete because such id does not exist");
       }
       categoryRepository.deleteById(id);
    }
}
