package com.flashsale.controller;

import com.flashsale.model.FlashSale;
import com.flashsale.model.FlashSaleProduct;
import com.flashsale.service.FlashSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/flashsales")
public class FlashSaleController {
    @Autowired
    private FlashSaleService flashSaleService;

    @PostMapping
    public FlashSale createFlashSale(@RequestBody FlashSale flashSale) {
        return flashSaleService.createFlashSale(flashSale);
    }

    @GetMapping
    public List<FlashSale> viewAllFlashSales() {
        return flashSaleService.getAllFlashSales();
    }

    @GetMapping("/{id}")
    public FlashSale getFlashSaleDetails(@PathVariable int id) {
        return flashSaleService.getFlashSaleById(id);
    }
    
    @PostMapping("/{id}/products")
    public FlashSaleProduct addProductToFlashSale(@PathVariable int id, @RequestBody FlashSaleProduct fspRequest) {
        return flashSaleService.addProductToSale(id, fspRequest);
    }
}