package com.example.demo.service;

import com.example.demo.model.dto.ProductDto;

import java.util.List;

public interface ProductService {
   List<ProductDto> getProducts();
   void createProduct(ProductDto productDto);
}
