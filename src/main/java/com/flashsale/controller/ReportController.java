package com.flashsale.controller;

import com.flashsale.model.FlashSale;
import com.flashsale.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    @Autowired
    private ReportService reportService;

    @GetMapping("/active-sales")
    public List<FlashSale> listCurrentlyActiveSales() {
        return reportService.getActiveFlashSales();
    }
    
    @GetMapping("/top-selling")
    public Map<String, String> generateTopSellingReport() {
        return reportService.getTopSellingReport();
    }
}