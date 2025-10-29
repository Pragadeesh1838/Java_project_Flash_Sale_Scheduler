package com.flashsale.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "orders") // This will store all completed orders
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderId;

    // --- Customer Details (from the form) ---
    private String customerName;
    private String phoneNumber;
    @Column(columnDefinition = "TEXT")
    private String shippingAddress;
    private String paymentMethod; // "COD" or "Online"
    
    // --- Product Details ---
    private int quantity;
    private BigDecimal totalAmount;

    // --- Links ---
    // Link to the user who bought it (for history)
    @ManyToOne
    @JoinColumn(name = "user_id") 
    private User user;

    // Link to the flash sale product that was bought
    @ManyToOne
    @JoinColumn(name = "fsp_id")
    private FlashSaleProduct flashSaleProduct;
    
    // --- Status ---
    private LocalDateTime orderDate;
    private String status;

    @PrePersist
    protected void onCreate() {
        orderDate = LocalDateTime.now();
        if (status == null) {
            status = "Confirmed";
        }
    }
}