package com.example.product.management.product.controller;


import com.example.product.management.product.dtos.request.ProductRequest;
import com.example.product.management.product.dtos.response.ProductResponse;
import com.example.product.management.product.entity.Product;
import com.example.product.management.product.serviceInteface.ProductServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    ProductServiceInterface productService;

    @PostMapping("/create")
    public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest request){
        ProductResponse response = productService.create(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<ProductResponse> update(@PathVariable Long id, @RequestBody ProductRequest request) {
        ProductResponse response = productService.update(id,request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProductResponse>> findAllProduct(){
        List<ProductResponse> productResponse = productService.getAll();
        return ResponseEntity.ok(productResponse);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> deletetheProduct(@PathVariable Long id){
         productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }





}
