package com.pppspring.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pppspring.demo.service.ProductService;
import com.pppspring.demo.wrapper.Products;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/products")
    public Products getProducts(@RequestParam String description) {
        return productService.getProductsByDescription(description);
    }

    @GetMapping("/products/total")
    public String getTotalPrice(@RequestParam String description) {
        Products products = productService.getProductsByDescription(description);
        return "Total Price: " + products.getTotalPrice();
    }
}
