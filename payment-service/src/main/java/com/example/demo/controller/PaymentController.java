package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Payment;
import com.example.demo.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	
	@Autowired
	private PaymentService service;

	
	@PostMapping("/create")
	public Payment create(@RequestParam Long orderId,@RequestParam double amount) throws Exception{
		return service.createPayment(orderId, amount);
}
	
	@PostMapping("/complete/{paymentId}")
	public Payment complete(@PathVariable Long paymentId) {
		return service.completePayment(paymentId);
		
	}
}