package com.scaler.EcomProductService.service;

import com.scaler.EcomProductService.dto.ProductListResponseDTO;
import com.scaler.EcomProductService.dto.ProductRequestDto;
import com.scaler.EcomProductService.dto.ProductResponseDto;
import com.scaler.EcomProductService.exception.ProductNotFoundException;
import com.scaler.EcomProductService.model.Product;

import java.util.List;

public interface ProductService {
    ProductListResponseDTO getAllProducts();

    ProductResponseDto getProductById(int id) throws ProductNotFoundException;
    ProductResponseDto createProduct(ProductRequestDto productRequestDto);
    boolean deleteProduct(int id);
    ProductResponseDto updateProduct(int id, ProductRequestDto productRequestDto);

}
