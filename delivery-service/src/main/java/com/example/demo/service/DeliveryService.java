package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.client.OrderClient;
import com.example.demo.entity.Delivery;
import com.example.demo.repository.DeliveryRepository;

@Service
public class DeliveryService {

    private final DeliveryRepository repo;
    private final OrderClient orderClient;

    public DeliveryService(DeliveryRepository repo, OrderClient orderClient) {
        this.repo = repo;
        this.orderClient = orderClient;
    }

    
    public Delivery assignDelivery(Long orderId) {

        Delivery delivery = new Delivery();
        delivery.setOrderId(orderId);
        delivery.setDeliveryPerson("Ravi");
        delivery.setStatus("ASSIGNED");

        return repo.save(delivery);
    }


    public Delivery updateStatus(Long deliveryId, String status) {

        Delivery delivery = repo.findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Not found"));

        delivery.setStatus(status);

        
        orderClient.updateOrderStatus(delivery.getOrderId(), status);

        return repo.save(delivery);
    }
}