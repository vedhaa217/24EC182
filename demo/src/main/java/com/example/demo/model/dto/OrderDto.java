package com.example.demo.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class OrderDto {
    private Integer orderId;
    private Integer productId;
    private Integer quantity;
    private LocalDate orderDate;
    private Double totalAmount;

    private ProductDto productDto;

}
