package com.example.demo.service;

import com.example.demo.client.OrderClient;
import com.example.demo.entity.Payment;
import com.example.demo.repository.PaymentRepository;
import com.razorpay.*;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository repo;
    private final OrderClient orderClient;

    @Value("${razorpay.key}")
    private String key;

    @Value("${razorpay.secret}")
    private String secret;

    public PaymentService(PaymentRepository repo, OrderClient orderClient) {
        this.repo = repo;
        this.orderClient = orderClient;
    }

    protected Order createRazorOrder(Long orderId, double amount) throws Exception {
        RazorpayClient client = new RazorpayClient(key, secret);

        JSONObject options = new JSONObject();
        options.put("amount", amount * 100);
        options.put("currency", "INR");
        options.put("receipt", "order_" + orderId);

        return client.orders.create(options);
    }

    public Payment createPayment(Long orderId, double amount) throws Exception {

        Order razorOrder = createRazorOrder(orderId, amount);

        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setAmount(amount);
        payment.setStatus("CREATED");
        payment.setRazorpayOrderId(razorOrder.get("id"));

        return repo.save(payment);
    }

    public Payment completePayment(Long paymentId) {

        Payment payment = repo.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus("SUCCESS");

        orderClient.updateStatus(payment.getOrderId(), "PAID");

        return repo.save(payment);
    }
}