package com.example.demo.controller;

import com.example.demo.model.dto.ProductDto;
import com.example.demo.service.ProductService;
import com.example.demo.service.impl.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private ProductService productservice;


    @GetMapping("/apple")
    public String getAppleProduct() {
        return "Hi, I'm Apple";
    }

    @GetMapping("/samsung")
    public String getSamsungProduct() {
        return "Hi, I'm Samsung";
    }

    @GetMapping("/allproducts")
    public List<ProductDto> getAllProductsProduct() {
        return productservice.getProducts();
    }
    @PutMapping("/createproduct")
    public void createProduct(@RequestBody ProductDto productDto){
        productservice.createProduct(productDto);
    }
}
