package com.ust.productsservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ust.productsservice.model.Products;
import com.ust.productsservice.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Products> getAllProducts() {
        return repository.findAll();
    }

    public Products getProductById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Products saveProduct(Products product) {
        return repository.save(product);
    }

    public Products updateProduct(Long id, Products product) {
        Products existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setImageUrl(product.getImageUrl());
        existing.setQuantity(product.getQuantity());
        existing.setCategory(product.getCategory());

        return repository.save(existing);
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}
