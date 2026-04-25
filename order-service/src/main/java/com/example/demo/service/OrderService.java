package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.client.ProductClient;
import com.example.demo.client.PaymentClient;
import com.example.demo.dto.Product;
import com.example.demo.entity.*;
import com.example.demo.repository.*;

@Service
public class OrderService {

    private final OrderRepository repo;
    private final CartRepository cartRepo;
    private final AddressRepository addressRepo;
    private final ProductClient productClient;
    private final PaymentClient paymentClient;

    public OrderService(OrderRepository repo,
                        CartRepository cartRepo,
                        AddressRepository addressRepo,
                        ProductClient productClient,
                        PaymentClient paymentClient) {
        this.repo = repo;
        this.cartRepo = cartRepo;
        this.addressRepo = addressRepo;
        this.productClient = productClient;
        this.paymentClient = paymentClient;
    }

    public Order placeOrder(String customerId, long addressId) {

        List<Cart> items = cartRepo.findByCustomerId(customerId);

        if (items.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        double total = 0;

        for (Cart item : items) {

            Product product = productClient.getProduct(item.getProductId());

            if (product == null) {
                throw new RuntimeException("Product not found");
            }

            if (product.getQuantity() < item.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }

            total += product.getPrice() * item.getQuantity();
        }

        Order order = new Order();
        order.setCustomerId(customerId);
        order.setAddressId(addressId);
        order.setTotalPrice(total);
        order.setStatus("CREATED");

        Order saved = repo.save(order);

        for (Cart item : items) {
            productClient.reduceStock(item.getProductId(), item.getQuantity());
        }

        paymentClient.createPayment(saved.getId(), total);

        cartRepo.deleteAll(items);

        return saved;
    }

    public Cart addToCart(Cart cart) {
        return cartRepo.save(cart);
    }

    public List<Cart> getCart(String customerId) {
        return cartRepo.findByCustomerId(customerId);
    }

    public Address addAddress(Address address) {
        return addressRepo.save(address);
    }

    public Order updateStatus(Long orderId, String status) {
        Order order = repo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return repo.save(order);
    }
}