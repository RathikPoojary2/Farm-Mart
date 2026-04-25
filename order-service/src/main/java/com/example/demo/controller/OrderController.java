package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Address;
import com.example.demo.entity.Cart;
import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

 
    @PostMapping("/cart/add")
    public Cart addToCart(@Valid @RequestBody Cart cart) {
        return service.addToCart(cart);
    }

    
    @GetMapping("/cart/{customerId}")
    public List<Cart> getCart(@PathVariable String customerId) {
        return service.getCart(customerId);
    }

    @PostMapping("/address")
    public Address addAddress(@RequestBody Address address) {
        return service.addAddress(address);
    }

    	
    @PostMapping("/place")
    public Order placeOrder(@RequestParam String customerId,
                            @RequestParam long addressId) {
        return service.placeOrder(customerId, addressId);
    }
    @PutMapping("/{orderId}")
    public Order updateStatus(@PathVariable Long orderId,@RequestParam String status) {
    	return service.updateStatus(orderId, status);
    }
}