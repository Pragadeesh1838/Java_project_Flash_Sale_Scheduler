package com.flashsale.service;

import com.flashsale.model.FlashSale;
import com.flashsale.repository.FlashSaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {
    @Autowired
    private FlashSaleRepository flashSaleRepository;
    
    public List<FlashSale> getActiveFlashSales() {
        return flashSaleRepository.findByStatus("Active");
    }
    
    public Map<String, String> getTopSellingReport() {
        return Map.of("status", "Top-selling report not yet implemented.");
    }
}