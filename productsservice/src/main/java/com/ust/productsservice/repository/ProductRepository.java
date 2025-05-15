package com.ust.productsservice.repository;

import com.ust.productsservice.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Products, Long> {}

