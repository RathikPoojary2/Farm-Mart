package com.example.demo.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.test.web.servlet.MockMvc;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import com.example.demo.entity.Cart;
import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;

@WebMvcTest(OrderController.class)
@AutoConfigureMockMvc(addFilters = false)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService service;

    @Test
    void testGetCart() throws Exception {
        when(service.getCart("cust1")).thenReturn(List.of(new Cart()));

        mockMvc.perform(get("/orders/cart/cust1"))
                .andExpect(status().isOk());
    }

    @Test
    void testPlaceOrder() throws Exception {
        when(service.placeOrder("cust1", 1L)).thenReturn(new Order());

        mockMvc.perform(post("/orders/place")
                .param("customerId", "cust1")
                .param("addressId", "1"))
                .andExpect(status().isOk());
    }
}