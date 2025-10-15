package com.example.demo.service.impl;

import com.example.demo.model.dto.OrderDto;
import com.example.demo.model.dto.ProductDto;
import com.example.demo.model.entity.OrderEntity;
import com.example.demo.model.entity.ProductEntity;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductDto> getProducts() {
        List<ProductDto> productDtos = new ArrayList<>();
        List<ProductEntity> productEntities = productRepository.findAll();

        for (int i = 0; i < productEntities.size(); i++) {

            ProductDto productDto = new ProductDto();
            ProductEntity productEntity = productEntities.get(i);

            productDto.setProductId(productEntity.getProductId());
            productDto.setProductName(productEntity.getProductName());
            productDto.setCategory(productEntity.getCategory());
            productDto.setPrice(productEntity.getPrice());
            productDto.setStockQuantity(productEntity.getStockQuantity());

            List<OrderEntity> orders = productEntity.getOrderEntities();
            List<OrderDto> orderDtos = new ArrayList<>();
            for(int j=0;j< orders.size();j++){
                OrderDto order = new OrderDto();
                OrderEntity entity = orders.get(j);
                order.setOrderDate(entity.getOrderDate());
                order.setOrderId(entity.getOrderId());
                order.setQuantity(entity.getQuantity());
                order.setTotalAmount(entity.getTotalAmount());

                orderDtos.add(order);
            }

            productDto.setOrderDtos(orderDtos);
            productDtos.add(productDto);

        }
        return productDtos;
    }

    @Override
    public void createProduct(ProductDto productDto) {
        ProductEntity productEntity=new ProductEntity();
        productEntity.setProductName(productDto.getProductName());
        productEntity.setCategory(productDto.getCategory());
        productEntity.setPrice(productDto.getPrice());
        productEntity.setStockQuantity(productDto.getStockQuantity());

        productRepository.save(productEntity);
    }


}


