package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.example.demo.client.OrderClient;
import com.example.demo.entity.Delivery;
import com.example.demo.repository.DeliveryRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

class DeliveryServiceTest {

    @Mock
    private DeliveryRepository repo;

    @Mock
    private OrderClient orderClient;

    @InjectMocks
    private DeliveryService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAssignDelivery() {
        Delivery saved = new Delivery();
        saved.setId(1L);
        saved.setOrderId(10L);
        saved.setStatus("ASSIGNED");

        when(repo.save(any(Delivery.class))).thenReturn(saved);

        Delivery result = service.assignDelivery(10L);

        assertEquals("ASSIGNED", result.getStatus());
        assertEquals(10L, result.getOrderId());
        verify(repo).save(any(Delivery.class));
    }

    
    @Test
    void testUpdateStatusSuccess() {
        Delivery delivery = new Delivery();
        delivery.setId(1L);
        delivery.setOrderId(10L);
        delivery.setStatus("ASSIGNED");

        when(repo.findById(1L)).thenReturn(Optional.of(delivery));
        when(repo.save(any(Delivery.class))).thenReturn(delivery);

        Delivery result = service.updateStatus(1L, "DELIVERED");

        assertEquals("DELIVERED", result.getStatus());

      
        verify(orderClient).updateOrderStatus(10L, "DELIVERED");

        verify(repo).save(delivery);
    }

    
    @Test
    void testUpdateStatusNotFound() {

        when(repo.findById(1L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.updateStatus(1L, "DELIVERED"));

        assertEquals("Not found", ex.getMessage());
    }
}