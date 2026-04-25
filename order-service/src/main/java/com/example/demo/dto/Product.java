package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class Product {

    private Long id;
    @NotBlank(message="Product name cannot be empty")
    private String name;
    
    @Positive(message="Price must be greater than 0")
    private double price;
    
    @Min(value=1,message="Quantity must be greater than or equal to 1")
    private int quantity;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getQuantity() {
    	return quantity;
    }
    public void setQuantity(int quantity) {
    	this.quantity=quantity;
    }
}