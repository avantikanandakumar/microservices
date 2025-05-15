package com.ust.productsservice.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ust.productsservice.model.Products;
import com.ust.productsservice.service.ProductService;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Products> getAll() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Products getById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PostMapping
    public Products create(@RequestBody Products product) {
        product.setProductId(null); // Ensure it's treated as new
        return productService.saveProduct(product);
    }

    @PutMapping("/{id}")
    public Products update(@PathVariable Long id, @RequestBody Products product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
