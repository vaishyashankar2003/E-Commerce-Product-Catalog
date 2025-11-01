package com.example.ecommerce;

import org.springframework.context.annotation.*;
import java.util.*;

@Configuration
public class AppConfig {

    @Bean
    public Product product1() {
        return new Product(1, "Laptop", 55000);
    }

    @Bean
    public Product product2() {
        return new Product(2, "Smartphone", 25000);
    }

    @Bean
    public Catalog catalog() {
        Catalog catalog = new Catalog();
        catalog.setCategoryName("Electronics");

   
        Set<Product> products = new HashSet<>(Arrays.asList(product1(), product2()));
        catalog.setProducts(products);


        Map<String, Double> offers = new HashMap<>();
        offers.put("Laptop", 10.0);
        offers.put("Smartphone", 5.0);
        catalog.setDiscountOffers(offers);

        return catalog;
    }
}
