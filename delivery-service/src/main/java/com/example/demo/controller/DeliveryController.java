package com.example.demo.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Delivery;
import com.example.demo.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    private final DeliveryService service;

    public DeliveryController(DeliveryService service) {
        this.service = service;
    }

    @PostMapping("/assign")
    public Delivery assign(@RequestParam Long orderId) {
        return service.assignDelivery(orderId);
    }

    @PutMapping("/{id}/status")
    public Delivery update(@PathVariable Long id,
                           @RequestParam String status) {
        return service.updateStatus(id, status);
    }
}