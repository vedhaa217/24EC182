package com.example.demo.service;

import com.example.demo.model.dto.OrderDto;

import java.util.List;

public interface OrderService {
        List<OrderDto> getOrders();
        void createOrder(OrderDto orderDto);
}
