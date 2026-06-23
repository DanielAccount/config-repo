package com.example.product.management.product.serviceImpl;


import com.example.product.management.product.client.CategoryClient;
import com.example.product.management.product.dtos.request.ProductRequest;
import com.example.product.management.product.dtos.response.ProductResponse;
import com.example.product.management.product.dtos.transfer.CategoryDTO;
import com.example.product.management.product.entity.Product;
import com.example.product.management.product.mapper.ProductMapper;
import com.example.product.management.product.repository.ProductRepository;
import com.example.product.management.product.serviceInteface.ProductServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class ProductServiceImpl implements ProductServiceInterface {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CategoryClient categoryClient;

    @Override
    public ProductResponse create(ProductRequest request) {
        Product product = ProductMapper.toEntity(request);

        Product savedProduct = productRepository.save(product);
        CategoryDTO categoryDTO = categoryClient.getCategoryById(savedProduct.getCategoryId());

        return ProductMapper.toResponse(savedProduct,categoryDTO);
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found"));

        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setCategoryId(request.getCategoryId());
        product.setStockQuantity(request.getStockQuantity());

        Product updatedProduct = productRepository.save(product);
        CategoryDTO categoryDTO = categoryClient.getCategoryById(updatedProduct.getCategoryId());
        return ProductMapper.toResponse(updatedProduct,categoryDTO);
    }

    @Override
    public List<ProductResponse> getAll() {
        List<Product> products = productRepository.findAll();
        List<CategoryDTO> categories = categoryClient.getAllCategory();

        Map<Long, CategoryDTO> categoryMap = categories.stream()
                .collect(Collectors.toMap(CategoryDTO::getId, cat -> cat));
        System.out.println(categoryMap);

        return products.stream()
                .map(product -> ProductMapper.toResponse(
                        product,
                        categoryMap.get(product.getCategoryId())
                ))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteProduct(Long id) {
        Product findProduct = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product could not be found"));

        productRepository.deleteById(findProduct.getId());
    }


}
