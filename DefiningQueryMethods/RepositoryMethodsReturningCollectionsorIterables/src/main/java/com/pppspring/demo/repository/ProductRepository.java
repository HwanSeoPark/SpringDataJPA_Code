package com.pppspring.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.util.Streamable;

import com.pppspring.demo.entity.Product;
import com.pppspring.demo.wrapper.Products;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
    Streamable<Product> findByDescriptionContaining(String description);
    
    Products findAllByDescriptionContaining(String description);
}
