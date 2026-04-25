package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.example.demo.client.OrderClient;
import com.example.demo.entity.Payment;
import com.example.demo.repository.PaymentRepository;
import com.razorpay.Order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

class PaymentServiceTest {

    @Mock
    private PaymentRepository repo;

    @Mock
    private OrderClient orderClient;

    @InjectMocks
    private PaymentService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreatePaymentSuccess() throws Exception {

        PaymentService spyService = Mockito.spy(service);

        Order razorOrder = mock(Order.class);
        when(razorOrder.get("id")).thenReturn("razor123");

        doReturn(razorOrder)
                .when(spyService)
                .createRazorOrder(1L, 100.0);

        Payment saved = new Payment();
        saved.setOrderId(1L);
        saved.setStatus("CREATED");

        when(repo.save(any(Payment.class))).thenReturn(saved);

        Payment result = spyService.createPayment(1L, 100.0);

        assertEquals("CREATED", result.getStatus());
        verify(repo).save(any(Payment.class));
    }

    @Test
    void testCompletePaymentSuccess() {

        Payment payment = new Payment();
        payment.setId(1L);
        payment.setOrderId(10L);
        payment.setStatus("CREATED");

        when(repo.findById(1L)).thenReturn(Optional.of(payment));
        when(repo.save(payment)).thenReturn(payment);

        Payment result = service.completePayment(1L);

        assertEquals("SUCCESS", result.getStatus());

        verify(orderClient).updateStatus(10L, "PAID");

        verify(repo).save(payment);
    }

    @Test
    void testCompletePaymentNotFound() {

        when(repo.findById(1L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.completePayment(1L));

        assertEquals("Payment not found", ex.getMessage());
    }
}