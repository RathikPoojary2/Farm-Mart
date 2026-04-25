package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.*;

import com.example.demo.client.PaymentClient;
import com.example.demo.client.ProductClient;
import com.example.demo.dto.Product;
import com.example.demo.entity.*;
import com.example.demo.repository.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

class OrderServiceTest {

    @Mock private OrderRepository repo;
    @Mock private CartRepository cartRepo;
    @Mock private AddressRepository addressRepo;
    @Mock private ProductClient productClient;
    @Mock private PaymentClient paymentClient;

    @InjectMocks
    private OrderService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testPlaceOrderSuccess() {

        Cart cart = new Cart();
        cart.setProductId(1L);
        cart.setQuantity(2);

        List<Cart> items = List.of(cart);

        Product product = new Product();
        product.setPrice(100);

        when(cartRepo.findByCustomerId("123")).thenReturn(items);
        when(productClient.getProduct(1L)).thenReturn(product);
        when(repo.save(any(Order.class))).thenAnswer(i -> i.getArgument(0));

        Order result = service.placeOrder("123", 1L);

        assertEquals(200, result.getTotalPrice());
        assertEquals("CREATED", result.getStatus());

        verify(paymentClient).createPayment(anyLong(), eq(200.0));
        verify(cartRepo).deleteAll(items);
    }

    @Test
    void testPlaceOrderCartEmpty() {

        when(cartRepo.findByCustomerId("123")).thenReturn(Collections.emptyList());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.placeOrder("123", 1L));

        assertEquals("Cart is empty", ex.getMessage());
    }

    @Test
    void testPlaceOrderProductNull() {

        Cart cart = new Cart();
        cart.setProductId(1L);
        cart.setQuantity(2);

        when(cartRepo.findByCustomerId("123")).thenReturn(List.of(cart));
        when(productClient.getProduct(1L)).thenReturn(null);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.placeOrder("123", 1L));

        assertEquals("Product not found", ex.getMessage());
    }

    @Test
    void testAddToCart() {
        Cart cart = new Cart();

        when(cartRepo.save(cart)).thenReturn(cart);

        Cart result = service.addToCart(cart);

        assertEquals(cart, result);
    }

    @Test
    void testGetCart() {
        List<Cart> list = List.of(new Cart());

        when(cartRepo.findByCustomerId("123")).thenReturn(list);

        List<Cart> result = service.getCart("123");

        assertEquals(1, result.size());
    }

    @Test
    void testAddAddress() {
        Address address = new Address();

        when(addressRepo.save(address)).thenReturn(address);

        Address result = service.addAddress(address);

        assertEquals(address, result);
    }

    @Test
    void testUpdateStatusSuccess() {

        Order order = new Order();
        order.setId(1L);

        when(repo.findById(1L)).thenReturn(Optional.of(order));
        when(repo.save(order)).thenReturn(order);

        Order result = service.updateStatus(1L, "PAID");

        assertEquals("PAID", result.getStatus());
    }

    @Test
    void testUpdateStatusNotFound() {

        when(repo.findById(1L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.updateStatus(1L, "PAID"));

        assertEquals("Order not found", ex.getMessage());
    }
}