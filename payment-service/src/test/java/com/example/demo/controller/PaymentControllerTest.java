package com.example.demo.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.entity.Payment;
import com.example.demo.service.PaymentService;

@WebMvcTest(PaymentController.class)
@AutoConfigureMockMvc(addFilters = false)
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PaymentService service;

    @Test
    void testCreatePayment() throws Exception {
        when(service.createPayment(1L, 100.0)).thenReturn(new Payment());

        mockMvc.perform(post("/payment/create")
                .param("orderId", "1")
                .param("amount", "100"))
                .andExpect(status().isOk());
    }

    @Test
    void testCompletePayment() throws Exception {
        when(service.completePayment(1L)).thenReturn(new Payment());

        mockMvc.perform(post("/payment/complete/1"))
                .andExpect(status().isOk());
    }
}