package com.example.product.management.product.serviceInteface;

import com.example.product.management.product.dtos.request.ProductRequest;
import com.example.product.management.product.dtos.response.ProductResponse;

import java.util.List;

public interface ProductServiceInterface {
    public ProductResponse create (ProductRequest request);
   public ProductResponse update (Long id, ProductRequest request);
   public List<ProductResponse> getAll();
   public void deleteProduct(Long id);

}
