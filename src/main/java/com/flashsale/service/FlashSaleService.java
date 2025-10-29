package com.flashsale.service;

import com.flashsale.model.FlashSale;
import com.flashsale.model.FlashSaleProduct;
import com.flashsale.model.Product;
import com.flashsale.repository.FlashSaleProductRepository;
import com.flashsale.repository.FlashSaleRepository;
import com.flashsale.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FlashSaleService {
    @Autowired
    private FlashSaleRepository flashSaleRepository;
    @Autowired
    private FlashSaleProductRepository flashSaleProductRepository;
    @Autowired
    private ProductRepository productRepository;

    public FlashSaleProduct getFlashSaleProductById(int fspId) {
    return flashSaleProductRepository.findById(fspId)
            .orElseThrow(() -> new RuntimeException("Flash Sale Product not found"));
}
    public List<FlashSaleProduct> getProductsForSale(int saleId) {
        return flashSaleProductRepository.findByFlashSaleSaleId(saleId);
    }

    public FlashSale createFlashSale(FlashSale flashSale) {
        return flashSaleRepository.save(flashSale);
    }

    public List<FlashSale> getAllFlashSales() {
        return flashSaleRepository.findAll();
    }

    public FlashSale getFlashSaleById(int id) {
        return flashSaleRepository.findById(id).orElse(null);
    }

    public FlashSaleProduct addProductToSale(int saleId, FlashSaleProduct fspRequest) {
        FlashSale sale = flashSaleRepository.findById(saleId)
            .orElseThrow(() -> new RuntimeException("Sale not found"));
            
        Product product = productRepository.findById(fspRequest.getProduct().getProductId())
            .orElseThrow(() -> new RuntimeException("Product not found"));

        fspRequest.setFlashSale(sale);
        fspRequest.setProduct(product);

        return flashSaleProductRepository.save(fspRequest);
    }
}