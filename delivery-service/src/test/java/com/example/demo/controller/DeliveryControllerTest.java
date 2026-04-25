package com.example.demo.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.example.demo.entity.Delivery;
import com.example.demo.service.DeliveryService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(DeliveryController.class)
class DeliveryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DeliveryService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAssignDelivery() throws Exception {

        Delivery delivery = new Delivery();
        delivery.setId(1L);
        delivery.setOrderId(10L);
        delivery.setStatus("ASSIGNED");

        when(service.assignDelivery(10L)).thenReturn(delivery);

        mockMvc.perform(post("/delivery/assign")
                .param("orderId", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ASSIGNED"))
                .andExpect(jsonPath("$.orderId").value(10));
    }

    @Test
    void testUpdateStatus() throws Exception {

        Delivery delivery = new Delivery();
        delivery.setId(1L);
        delivery.setOrderId(10L);
        delivery.setStatus("DELIVERED");

        when(service.updateStatus(1L, "DELIVERED")).thenReturn(delivery);

        mockMvc.perform(put("/delivery/1/status")
                .param("status", "DELIVERED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DELIVERED"));
    }

   
}