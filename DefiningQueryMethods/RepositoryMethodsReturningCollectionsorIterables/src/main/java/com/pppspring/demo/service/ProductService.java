package com.pppspring.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.pppspring.demo.repository.ProductRepository;
import com.pppspring.demo.wrapper.Products;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Products getProductsByDescription(String description) {
        return productRepository.findAllByDescriptionContaining(description);
    }

    public void printTotalPrice(String description) {
        Products products = getProductsByDescription(description);
        
        System.out.println("Total Price: " + products.getTotalPrice());
    }
}