package com.example.demo.controller;

import com.example.demo.model.dto.OrderDto;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.lang.String;
import java.util.List;

@RestController


public class OrderProductController {
    @Autowired
    private OrderService orderproductService;
    private String Orderproductsimpl;

    @GetMapping("/appleOrder")
    public java.lang.String getAppleOrder() {
        return "Your order from apple is conformed";
    }

    @GetMapping("/samsungorder")
    public java.lang.String getSamsungOrder() {
        return "Your order from Samsung is conformed";
    }

    @GetMapping("/allorders")
    public List<OrderDto> getAllOrders() {
        return orderproductService.getOrders();
    }

    @PutMapping("/createorder")
    public void createOrder(@RequestBody OrderDto orderDto) {
        orderproductService.createOrder(orderDto);
    }

}
