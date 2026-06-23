package com.example.product.management.product.dtos.response;

import com.example.product.management.product.dtos.transfer.CategoryDTO;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;

    private CategoryDTO categoryDTO;
}
