package com.example.demo.service.impl;

import com.example.demo.model.dto.OrderDto;
import com.example.demo.model.entity.OrderEntity;
import com.example.demo.repository.OrderRepository;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderProductimpl implements OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Override
    public List<OrderDto> getOrders() {
        List<OrderDto> orderDtos = new ArrayList<>();
        List<OrderEntity> orderEntities = orderRepository.findAll();

        for (int i = 0; i < orderEntities.size(); i++) {
            OrderEntity orderEntity= orderEntities.get(i);
            OrderDto odto = new OrderDto();
            odto.setOrderId(orderEntity.getOrderId());
            odto.setQuantity(orderEntity.getQuantity());
            odto.setOrderDate(orderEntity.getOrderDate());
            odto.setTotalAmount(orderEntity.getTotalAmount());

            orderDtos.add(odto);
        }

        return orderDtos;
    }

    @Override
    public void createOrder(OrderDto orderDto){
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setQuantity(orderDto.getQuantity());
        orderEntity.setOrderDate(orderDto.getOrderDate());
        orderEntity.setTotalAmount(orderDto.getTotalAmount());

        orderRepository.save(orderEntity);
    }
}

