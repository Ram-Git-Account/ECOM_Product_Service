package com.scaler.EcomProductService.service;

import com.scaler.EcomProductService.client.FakeStoreAPIClient;
import com.scaler.EcomProductService.dto.*;
import com.scaler.EcomProductService.exception.ProductNotFoundException;
import com.scaler.EcomProductService.mapper.ProductMapper;
import com.scaler.EcomProductService.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import static com.scaler.EcomProductService.utils.ProductUtils.isNull;


import java.util.List;
@Service("fakeStoreProductService")
public class FakeStoreProductSevice implements ProductService {

    private RestTemplateBuilder restTemplateBuilder;

    @Autowired
    private FakeStoreAPIClient fakeStoreAPIClient;

    public FakeStoreProductSevice(RestTemplateBuilder restTemplateBuilder){
        this.restTemplateBuilder = restTemplateBuilder;
    }
    @Override
    public ProductListResponseDTO getAllProducts() {

      List<FakeStoreProductResponseDTO> fakeStoreProductResponseDTOS = fakeStoreAPIClient.getAllProducts();
      ProductListResponseDTO productListResponseDTO = new ProductListResponseDTO();
      /*
      now we need to convert each element of fakeStoreProductResponseDTOs  ProductResponseDTO and
      store in productListResponseDTO.
       */
        for(FakeStoreProductResponseDTO fakeStoreProductResponseDTO : fakeStoreProductResponseDTOS){
            ProductResponseDto productResponseDto =
                    ProductMapper.fakeProductResponseToProductResponse(fakeStoreProductResponseDTO);
            productListResponseDTO.getProducts().add(productResponseDto);
        }
          return productListResponseDTO;
    }

    @Override
    public ProductResponseDto getProductById(int id) throws ProductNotFoundException {
       FakeStoreProductResponseDTO fakeStoreProductResponseDTO = fakeStoreAPIClient.getProductById(id);
       if(isNull(fakeStoreProductResponseDTO)){

           throw new ProductNotFoundException("Product not found with id : " + id);
       }
       return ProductMapper.fakeProductResponseToProductResponse(fakeStoreProductResponseDTO);
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {

        FakeStoreProductRequestDTO fakeStoreProductRequestDTO = ProductMapper.productRequestToFakeStoreProductRequest(productRequestDto);
        FakeStoreProductResponseDTO fakeStoreProductResponseDTO = fakeStoreAPIClient.createProduct(fakeStoreProductRequestDTO);
        return ProductMapper.fakeProductResponseToProductResponse(fakeStoreProductResponseDTO);

    }

    @Override
    public boolean deleteProduct(int id) {

        fakeStoreAPIClient.deleteProduct(id);
        return true;
    }
    //ToDo : complete This
    @Override
    public ProductResponseDto updateProduct(int id,  ProductRequestDto productRequestDto) {
        FakeStoreProductResponseDTO fakeStoreProductResponseDTO =
                fakeStoreAPIClient.updateProduct(id,
                        ProductMapper.productRequestToFakeStoreProductRequest(productRequestDto));
        return ProductMapper.fakeProductResponseToProductResponse(fakeStoreProductResponseDTO);


    }
}
