package com.flashsale.controller;

import com.flashsale.service.FlashSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class FlashSaleViewController {

    @Autowired
    private FlashSaleService flashSaleService;

    // Serves the main dashboard
    @GetMapping("/dashboard")
    public String getDashboard(Model model) {
        var allFlashSales = flashSaleService.getAllFlashSales(); 
        model.addAttribute("sales", allFlashSales); 
        return "dashboard"; 
    }

    // Serves the product list page
    @GetMapping("/flashsales/{id}")
    public String getSaleDetailsPage(@PathVariable int id, Model model) {
        var sale = flashSaleService.getFlashSaleById(id);
        var products = flashSaleService.getProductsForSale(id);

        model.addAttribute("sale", sale);
        model.addAttribute("products", products);

        return "sale-details";
    }
}