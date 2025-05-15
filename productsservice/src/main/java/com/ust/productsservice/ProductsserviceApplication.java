package com.ust.productsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;

@SpringBootApplication
public class ProductsserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductsserviceApplication.class, args);
	}



}
