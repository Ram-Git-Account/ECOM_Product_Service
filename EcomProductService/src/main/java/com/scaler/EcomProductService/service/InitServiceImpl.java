package com.scaler.EcomProductService.service;


import com.scaler.EcomProductService.model.Category;
import com.scaler.EcomProductService.model.Order;
import com.scaler.EcomProductService.model.Price;
import com.scaler.EcomProductService.model.Product;
import com.scaler.EcomProductService.repository.CategoryRepository;
import com.scaler.EcomProductService.repository.OrderRepository;
import com.scaler.EcomProductService.repository.PriceRepository;
import com.scaler.EcomProductService.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class InitServiceImpl implements InitService{

        @Autowired
        private ProductRepository productRepository;

        @Autowired
        private PriceRepository priceRepository;

        @Autowired
        private OrderRepository orderRepository;
        @Autowired
        private CategoryRepository categoryRepository;


        @Autowired
    public InitServiceImpl(ProductRepository productRepository, PriceRepository priceRepository, OrderRepository orderRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.priceRepository = priceRepository;
        this.orderRepository = orderRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void initialise(){
        Category electronics = new Category();
        electronics.setCategoryname("Electronics");

        Category savedCategory = categoryRepository.save(electronics);//insert and update -> upsert.

       Price priceIphone = new Price();
       priceIphone.setCurrency("INR");
       priceIphone.setAmount(100000);
       priceIphone.setDiscount(0);

        Price priceMacbook = new Price();
        priceMacbook.setCurrency("INR");
        priceMacbook.setAmount(200000);
        priceMacbook.setDiscount(0);

        Price priceWatch = new Price();
        priceWatch.setCurrency("INR");
        priceWatch.setAmount(40000);
        priceWatch.setDiscount(0);

        priceIphone = priceRepository.save(priceIphone); //saving in the same Object.
        priceMacbook = priceRepository.save(priceMacbook); //saving in the same object.
        priceWatch = priceRepository.save(priceWatch); //saving in the same object.

        Product iphone = new Product();
        iphone.setTitle("Iphone 15 Pro");
        iphone.setDescription("Best Iphone ever");
        iphone.setImage("http://someImageURL");
        iphone.setPrice(priceIphone);
        iphone.setCategory(electronics);
        iphone = productRepository.save(iphone);

        Product macbook = new Product();
        macbook.setTitle("macbook 15 Pro");
        macbook.setDescription("Best Iphone ever");
        macbook.setImage("http://someImageURL");
        macbook.setPrice(priceMacbook);
        macbook.setCategory(electronics);
        macbook = productRepository.save(macbook);

        Product watch = new Product();
        watch.setTitle("watch 15 Pro");
        watch.setDescription("Watch series 10");
        watch.setImage("http://someImageURL");
        watch.setPrice(priceWatch);
        watch.setCategory(electronics);
        watch = productRepository.save(watch);


        Order order = new Order();
        order.setProduct(List.of(iphone, macbook, watch));
        order = orderRepository.save(order);
    }
}
