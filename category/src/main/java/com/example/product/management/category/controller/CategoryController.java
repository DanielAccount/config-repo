package com.example.product.management.category.controller;


import com.example.product.management.category.dtos.request.CategoryRequest;
import com.example.product.management.category.dtos.response.CategoryResponse;
import com.example.product.management.category.service.CategoryInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryInterface categoryInterface;

    @GetMapping("/all")
    public ResponseEntity<List<CategoryResponse>> getAll(){
        List<CategoryResponse> category = categoryInterface.findAll();
        return ResponseEntity.ok(category);
    }

    @PostMapping("/create")
    public ResponseEntity<CategoryResponse> create(@RequestBody CategoryRequest categoryRequest){
        CategoryResponse response = categoryInterface.createCategory(categoryRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable Long id){
        CategoryResponse categoryResponse = categoryInterface.findById(id);
        return ResponseEntity.ok(categoryResponse);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        categoryInterface.deleteCategory(id);
        return ResponseEntity.noContent().build(); //Http 204
    }






}
