package com.example.product.management.product.client;

import com.example.product.management.product.dtos.transfer.CategoryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


import java.util.List;

@FeignClient(name = "category", url = "http://localhost:8081")
public interface CategoryClient {

    @GetMapping("/api/category/{id}")
    public CategoryDTO getCategoryById(@PathVariable Long id);

    @GetMapping("/api/category/all")
    public List<CategoryDTO> getAllCategory();
}
