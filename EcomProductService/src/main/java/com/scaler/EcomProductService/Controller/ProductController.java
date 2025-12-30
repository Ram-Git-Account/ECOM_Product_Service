package com.scaler.EcomProductService.Controller;

import com.scaler.EcomProductService.dto.ProductListResponseDTO;
import com.scaler.EcomProductService.dto.ProductRequestDto;
import com.scaler.EcomProductService.dto.ProductResponseDto;
import com.scaler.EcomProductService.exception.ProductNotFoundException;
import com.scaler.EcomProductService.model.Category;
import com.scaler.EcomProductService.model.Price;
import com.scaler.EcomProductService.model.Product;
import com.scaler.EcomProductService.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
public class ProductController {


    private final ProductService productService;


    //commented field injection and implemented Constructor injection.
    @Autowired
    public ProductController(@Qualifier("fakeStoreProductService") ProductService productService) {
        this.productService = productService;
    }


/*
    Field Injection
    @Autowired
    @Qualifier("fakeStoreProductService")   //fakestoreproductservice implementation injects into the object.
    private ProductService productService;

 */

    @GetMapping("/products")
    public ResponseEntity getAllProducts(){

        /*
         // Demo to check working of RESTAPI
        ProductResponseDto p1 = new ProductResponseDto();
        p1.setId(1);
        p1.setTitle("Iphone 15 pro");
        p1.setPrice(150000);
        p1.setImage("https://www.google.com/imgres?q=iphone%2015%20pro&imgurl=https%3A%2F%2Fstatic.digit.in%2FiPhone-15-Pro-review-10.jpg&imgrefurl=https%3A%2F%2Fwww.digit.in%2Freviews%2Fmobile-phones%2Fiphone-15-pro-review-biggest-iphone-upgrade-mired-by-issues.html&docid=i6Kbuc4DgQZeHM&tbnid=NU3RvgY-0FgzlM&vet=12ahUKEwihhPi2i_OKAxWkUWwGHbJ2NjAQM3oECFwQAA..i&w=1280&h=720&hcb=2&ved=2ahUKEwihhPi2i_OKAxWkUWwGHbJ2NjAQM3oECFwQAA");
        p1.setDescription("Kafi mehanga hein");
        p1.setCategory("Electronics");

        ProductResponseDto p2 = new ProductResponseDto();
        p2.setId(2);
        p2.setTitle("Macbook pro");
        p2.setPrice(250000);
        p2.setImage("https://www.google.com/imgres?q=macbook%20pro&imgurl=https%3A%2F%2Fwww.macworld.com%2Fwp-content%2Fuploads%2F2025%2F01%2Fmacbook-pro-back-colors.jpg%3Fquality%3D50%26strip%3Dall&imgrefurl=https%3A%2F%2Fwww.macworld.com%2Farticle%2F669997%2Fbest-macbook-apple-laptop.html&docid=iAXJ0SV3XiQ7hM&tbnid=UgYn0VBslwyztM&vet=12ahUKEwjz9Mbbi_OKAxUfh68BHc-dIKgQM3oECCMQAA..i&w=3000&h=1687&hcb=2&ved=2ahUKEwjz9Mbbi_OKAxUfh68BHc-dIKgQM3oECCMQAA");
        p2.setDescription("Kafi mehanga hein");
        p2.setCategory("Electronics");

         */

        ProductListResponseDTO response = productService.getAllProducts();
       // List<ProductResponseDto> products = Arrays.asList(p1, p2);

        return ResponseEntity.ok(response);


    }

    @GetMapping("/products/{id}")
    public ResponseEntity getProductFromId(@PathVariable("id") int id) throws ProductNotFoundException {

        // Demo for FakestoreAPi calling through postman.
        ProductResponseDto response = productService.getProductById(id);//pathparams for arguments i am calling here directly.
        return ResponseEntity.ok(response);
    }

    @PostMapping("/products")
    public ResponseEntity createProduct(@RequestBody ProductRequestDto productRequestDto){
        ProductResponseDto responseDto = productService.createProduct(productRequestDto);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity deleteProductById(@PathVariable("id") int id){
        boolean response = productService.deleteProduct(id);
        return  ResponseEntity.ok(response);

    }

    @PutMapping("/products/{id}")
    public ResponseEntity updateProductById(@PathVariable("id") int id,
                                            @RequestBody ProductRequestDto productRequestDto) throws ProductNotFoundException {
        // Convert ProductRequestDto to Product model
        ProductResponseDto existingProduct = productService.getProductById(id);
        if (existingProduct == null) {
            throw new ProductNotFoundException("Product not found with id : " + id);
        }

        // Update fields
        existingProduct.setTitle(productRequestDto.getTitle());
        existingProduct.setPrice(productRequestDto.getPrice());
        existingProduct.setCategory(productRequestDto.getCategory());
        existingProduct.setDescription(productRequestDto.getDescription());
        existingProduct.setImage(productRequestDto.getImage());

        // Here you would typically call a service method to save the updated product
        // For demonstration, we'll assume the update is successful and return the updated product


        ProductRequestDto updatedProduct = new ProductRequestDto();
        updatedProduct.setTitle(existingProduct.getTitle());
        updatedProduct.setPrice(existingProduct.getPrice());
        updatedProduct.setCategory(existingProduct.getCategory());
        updatedProduct.setDescription(existingProduct.getDescription());
        updatedProduct.setImage(existingProduct.getImage());


        return ResponseEntity.ok(updatedProduct);
    }

}
