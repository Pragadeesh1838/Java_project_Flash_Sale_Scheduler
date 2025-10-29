package com.flashsale.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime; // Use modern time class
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore; // Import Jackson annotation

@Data
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productId;

    private String name;
    private String category;
    private String imageUrl; // Field for image path
    
    @Column(precision = 10, scale = 2)
    private BigDecimal price; // Use BigDecimal for currency
    
    private int stockQuantity; // Total stock available (not specific to a sale)
    
    private LocalDateTime createdAt; // Use modern time class

    // RELATIONSHIP: Product is in many FlashSaleProducts
    @JsonIgnore // Tells Jackson to IGNORE this list when creating Product JSON
    @OneToMany(mappedBy = "product")
    private List<FlashSaleProduct> flashSaleLinks;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now(); // Use modern time class
    }
}