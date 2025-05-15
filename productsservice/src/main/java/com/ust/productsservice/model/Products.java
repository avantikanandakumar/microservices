package com.ust.productsservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Products {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String name;
    private double price;
    private String imageUrl;
    private int quantity;

    @Enumerated(EnumType.STRING)
    private Category category;

    public enum Category {
        electronics, mobile, laptop
    }
}
