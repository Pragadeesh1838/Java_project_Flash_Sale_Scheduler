package com.flashsale.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonBackReference; // Import Jackson annotation

@Data
@Entity
@Table(name = "flashsaleproducts")
public class FlashSaleProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int fspId;

    // RELATIONSHIP: Link to the FlashSale
    @JsonBackReference // Tells Jackson this is the "back" side, DO NOT include flashSale in JSON here
    @ManyToOne
    @JoinColumn(name = "sale_id", nullable = false)
    private FlashSale flashSale;

    // RELATIONSHIP: Link to the Product
    // No Jackson annotation needed here, as Product doesn't link back to FlashSaleProduct directly
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(precision = 10, scale = 2)
    private BigDecimal discountedPrice;

    private int stockQuantity; // Stock allocated *for this sale*
}