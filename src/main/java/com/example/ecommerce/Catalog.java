package com.example.ecommerce;

import java.util.*;

public class Catalog {
    private String categoryName;
    private Set<Product> products;
    private Map<String, Double> discountOffers;

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setProducts(Set<Product> products) {
        this.products = products;
    }

    public void setDiscountOffers(Map<String, Double> discountOffers) {
        this.discountOffers = discountOffers;
    }

    public void showCatalogDetails() {
        System.out.println("\n Category: " + categoryName);
        System.out.println("Products:");
        if (products != null) {
            for (Product p : products) p.showProduct();
        } else {
            System.out.println("No products available");
        }

        System.out.println("Discount Offers:");
        if (discountOffers != null && !discountOffers.isEmpty()) {
            discountOffers.forEach((k, v) -> System.out.println(k + " → " + v + "% off"));
        } else {
            System.out.println("No discount offers available");
        }
    }
}
