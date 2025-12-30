package com.scaler.EcomProductService.client;

import com.scaler.EcomProductService.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class FakeStoreAPIClient {

    private RestTemplateBuilder restTemplateBuilder;

   // @Value("${fakestore.api.url}")
    private String fakeStoreAPIURL;

    @Value("${fakestore.api.path.product}")  //Field Injection of application.properties variables
    private String fakeStoreAPIPathProduct;

                              //constructor Injection of application.properties variables
    public FakeStoreAPIClient(RestTemplateBuilder restTemplateBuilder,
                              @Value("${fakestore.api.url}") String fakeStoreAPIURL){
        this.restTemplateBuilder = restTemplateBuilder;
        this.fakeStoreAPIURL = fakeStoreAPIURL;
    }

    public FakeStoreProductResponseDTO createProduct(FakeStoreProductRequestDTO fakeStoreProductRequestDTO){
        String createProductURL = fakeStoreAPIURL + fakeStoreAPIPathProduct ;
        RestTemplate restTemplate = restTemplateBuilder.build();
        ResponseEntity<FakeStoreProductResponseDTO> productResponse =
                restTemplate.postForEntity(createProductURL, fakeStoreProductRequestDTO, FakeStoreProductResponseDTO.class);
        /*
        The server responds with the details of the newly created resource, including the auto-generated id.
        Since your RestTemplate.postForEntity() is configured to parse the response body into a FakeStoreProductResponseDTO,
        it maps the server's response (including the id) to your FakeStoreProductResponseDTO object.
         */
        return productResponse.getBody();
    }

    public FakeStoreProductResponseDTO getProductById(int id){
        String getProductByidURL = fakeStoreAPIURL  + fakeStoreAPIPathProduct + "/" + id;
        RestTemplate restTemplate = restTemplateBuilder.build();
        ResponseEntity<FakeStoreProductResponseDTO> productResponse =
                restTemplate.getForEntity(getProductByidURL, FakeStoreProductResponseDTO.class);
        return productResponse.getBody();
    }

    public List<FakeStoreProductResponseDTO> getAllProducts(){
        String getAllProductsURL = fakeStoreAPIURL + fakeStoreAPIPathProduct;
        RestTemplate restTemplate = restTemplateBuilder.build();
        ResponseEntity<FakeStoreProductResponseDTO[]> productresponseArray =
                restTemplate.getForEntity(getAllProductsURL, FakeStoreProductResponseDTO[].class);
        //we will get repsonse as array so we taken array, now we need to add the data on list. (in ProductListResponseDTO)
       return List.of(productresponseArray.getBody());
        }

        public void deleteProduct(int id){
            String productDeleteURL = fakeStoreAPIURL  + fakeStoreAPIPathProduct + "/" + id;
            RestTemplate restTemplate = restTemplateBuilder.build();
            restTemplate.delete(productDeleteURL);
        }

        public FakeStoreProductResponseDTO updateProduct(int id, FakeStoreProductRequestDTO fakeStoreProductRequestDTO){
            String updateProductURL = fakeStoreAPIURL  + fakeStoreAPIPathProduct + "/" + id;
            RestTemplate restTemplate = restTemplateBuilder.build();
            restTemplate.put(updateProductURL, fakeStoreProductRequestDTO);
            // After updating, you might want to fetch the updated product details
            String getProductByidURL = fakeStoreAPIURL  + fakeStoreAPIPathProduct + "/" + id;

            ResponseEntity<FakeStoreProductResponseDTO> productResponse =
                    restTemplate.getForEntity(getProductByidURL, FakeStoreProductResponseDTO.class);
            return productResponse.getBody();

        }
    }

