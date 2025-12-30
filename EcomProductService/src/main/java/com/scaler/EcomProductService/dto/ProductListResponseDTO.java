package com.scaler.EcomProductService.dto;

import java.util.ArrayList;
import java.util.List;

public class ProductListResponseDTO {
    private List<ProductResponseDto> products;

    public ProductListResponseDTO() {
        this.products = new ArrayList<>();
    }

    public List<ProductResponseDto> getProducts() {
        return products;
    }

    public void setProducts(List<ProductResponseDto> products) {
        this.products = products;
    }
}
