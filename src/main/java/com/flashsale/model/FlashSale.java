package com.flashsale.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime; // Use modern time class
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference; // Import Jackson annotation

@Data
@Entity
@Table(name = "flashsales")
public class FlashSale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int saleId;

    private String title;
    private LocalDateTime startTime; // Updated to LocalDateTime
    private LocalDateTime endTime;   // Updated to LocalDateTime
    private String status;           // Scheduled / Active / Completed
    private LocalDateTime createdAt; // Updated to LocalDateTime

    // RELATIONSHIP: FlashSale has many FlashSaleProducts
    @JsonManagedReference // Tells Jackson this is the "main" side to include
    @OneToMany(mappedBy = "flashSale")
    private List<FlashSaleProduct> productsInSale;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now(); // Use modern time class
        if (status == null) {
            status = "Scheduled"; // Default status
        }
    }
}