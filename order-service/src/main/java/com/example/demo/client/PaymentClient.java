package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "PAYMENT-SERVICE")
public interface PaymentClient {

    @PostMapping("/payment/create")
    void createPayment(@RequestParam("orderId") Long orderId,
                       @RequestParam("amount") double amount);
}



