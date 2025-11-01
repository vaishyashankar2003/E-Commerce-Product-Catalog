package com.example.ecommerce;

public class Product {
	    private int productId;
	    private String productName;
	    private double price;
	    
		public Product(int productId, String productName, double price) {
			super();
			this.productId = productId;
			this.productName = productName;
			this.price = price;
		}
		 public void showProduct() {
		        System.out.println(productId + " - " + productName + " : ₹" + price);
		    }
}

/**
Question 2 — E-Commerce Product Catalog

Objective
Use setter and constructor injection in Spring Core with Map and Set properties for an e-commerce system.

Classes

1️.Product
Fields: int productId, String productName, double price
Injection: Constructor injection

2️.Catalog
Fields: String categoryName, Set<Product> products, Map<String, Double> discountOffers
Injection: Setter injection

Method: showCatalogDetails()

3️.AppConfig

Define all beans using @Configuration and @Bean.


Category: Electronics
Products:
2 - Smartphone : ₹25000.0
1 - Laptop : ₹55000.0
Discount Offers:
Laptop → 10.0% off
Smartphone → 5.0% off


**/